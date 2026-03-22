package com.localdev.ai_orchestrator.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class OllamaClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String askLLM(String prompt) {

        Map<String, Object> body = Map.of(
                "model", "llama3.2",
                "prompt", prompt,
                "stream", false
        );

        Map response = restTemplate.postForObject(
                "http://localhost:11434/api/generate",
                body,
                Map.class
        );

        return response.get("response").toString();
    }
}