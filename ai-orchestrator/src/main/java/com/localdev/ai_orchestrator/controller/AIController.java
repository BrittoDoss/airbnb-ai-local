package com.localdev.ai_orchestrator.controller;

import com.localdev.ai_orchestrator.model.ChatRequest;
import com.localdev.ai_orchestrator.model.ChatResponse;
import com.localdev.ai_orchestrator.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AIController {

    private final AIService service;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String reply = service.process(
                request.getMessage(),
                request.getSessionId()
        );
        return new ChatResponse(reply);
    }
}