package com.localdev.ai_orchestrator.service;

import com.localdev.ai_orchestrator.client.MCPClient;
import com.localdev.ai_orchestrator.client.OllamaClient;
import com.localdev.ai_orchestrator.guardrail.GuardrailService;
import com.localdev.ai_orchestrator.memory.ConversationContext;
import com.localdev.ai_orchestrator.memory.MemoryService;
import com.localdev.ai_orchestrator.observability.AIDecisionLog;
import com.localdev.ai_orchestrator.prompt.PromptTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class AIService {

    private final MCPClient mcpClient;
    private final OllamaClient ollamaClient;
    private final GuardrailService guardrailService;
    private final MemoryService memoryService;
    private final PromptTemplate promptTemplate;
    private int toolCalls = 0;
    private int failures = 0;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String process(String message, String sessionId) {

        log.info("REQUEST | sessionId={} | message={}", sessionId, message);

        try {
            // 1. Load memory
            ConversationContext context = memoryService.get(sessionId);
            log.info("Memory: {}", context);

            // 2. Build prompt
            String prompt = promptTemplate.getPrompt(message);
            String promptVersion = promptTemplate.getVersion();
            log.info("PROMPT_VERSION | {}", promptVersion);

            // 3. Call LLM
            String llmResponse = ollamaClient.askLLM(prompt);

            log.info("LLM_RAW_RESPONSE | {}", llmResponse);

            // 4. Clean JSON
            String cleaned = llmResponse.trim();
            int start = cleaned.indexOf("{");
            int end = cleaned.lastIndexOf("}");
            if (start != -1 && end != -1) {
                cleaned = cleaned.substring(start, end + 1);
            }

            Map<String, Object> response =
                    objectMapper.readValue(cleaned, Map.class);

            // 5. Execute steps
            if (response.containsKey("steps")) {

                List<Map<String, Object>> steps =
                        (List<Map<String, Object>>) response.get("steps");

                log.info("PARSED_STEPS | {}", steps);

                Object lastResult = null;

                for (Map<String, Object> step : steps) {

                    String action = (String) step.get("action");

                    Map<String, Object> input =
                            step.get("input") != null
                                    ? (Map<String, Object>) step.get("input")
                                    : new HashMap<>();

                    log.info("TOOL_EXECUTION | action={} | input={}", action, input);

                    // 🔐 Guardrail (safe)
                    try {
                        guardrailService.validateTool(action);
                    } catch (Exception ex) {
                        failures++;
                        log.warn("Blocked unknown tool: {}", action);
                        return "I cannot perform that action.";
                    }

                    // 🔥 Ensure semantic query exists
                    if ("semantic_search".equals(action)) {
                        if (input.get("query") == null) {
                            input.put("query", message);
                        }
                    }

                    // 🔥 BOOKING WITH RETRY
                    if ("create_booking".equals(action)) {

                        List<Map<String, Object>> listings = context.getLastListings();
                        log.info("Listings from memory: {}", listings);

                        if (listings == null || listings.isEmpty()) {
                            return "No listings available to book.";
                        }

                        for (Map<String, Object> listing : listings) {
                            try {
                                Map<String, Object> bookingInput = new HashMap<>();

                                bookingInput.put("listingId", listing.get("id"));
                                bookingInput.put("userId", 101);

                                LocalDate startDate = LocalDate.now().plusDays(7);
                                LocalDate endDate = startDate.plusDays(2);

                                bookingInput.put("startDate", startDate.toString());
                                bookingInput.put("endDate", endDate.toString());

                                log.info("Trying booking: {}", bookingInput);

                                mcpClient.execute("create_booking", bookingInput);

                                return "✅ Booking successful for: " + listing.get("title");

                            } catch (Exception ex) {
                                failures++;
                                log.warn("Booking failed for listing {}", listing.get("id"));
                            }
                        }

                        return "❌ All listings unavailable. Try different dates.";
                    }

                    // 🔥 NORMAL TOOL EXECUTION
                    lastResult = mcpClient.execute(action, input);

                    // 🔥 MEMORY STORE (FIXED for semantic_search)
                    if ("search_listings".equals(action) || "semantic_search".equals(action)) {

                        Map resultMap = (Map) lastResult;

                        if (resultMap.get("data") instanceof List) {
                            context.setLastListings(
                                    (List<Map<String, Object>>) resultMap.get("data")
                            );
                        }
                    }

                    log.info("TOOL_RESULT | action={} | result={}", action, lastResult);

                    AIDecisionLog decision = AIDecisionLog.builder()
                            .sessionId(sessionId)
                            .userMessage(message)
                            .llmResponse(llmResponse)
                            .action(action)
                            .input(input)
                            .result(lastResult)
                            .build();

                    log.info("AI_DECISION | {}", decision);

                    toolCalls++;
                }

                // Save memory
                memoryService.save(sessionId, context);


                return lastResult != null ? lastResult.toString() : "Done";
            }

            log.info("METRICS | toolCalls={} | failures={}", toolCalls, failures);

            return (String) response.get("message");

        } catch (Exception e) {

            String errorMessage = e.getMessage();
            log.error("Error: ", e);

            if (errorMessage != null && errorMessage.contains("already booked")) {
                return "This listing is already booked. Try another.";
            }

            return "Something went wrong: " + errorMessage;
        }
    }
}