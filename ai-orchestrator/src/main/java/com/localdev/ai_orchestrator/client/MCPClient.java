package com.localdev.ai_orchestrator.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class MCPClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public Object searchListings() {
        Map<String, Object> request = Map.of(
                "toolName", "search_listings",
                "input", Map.of()
        );

        return restTemplate.postForObject(
                "http://localhost:8083/mcp/execute",
                request,
                Object.class
        );
    }

    public Object execute(String toolName, Object input) {

        Map<String, Object> request = Map.of(
                "toolName", toolName,
                "input", input
        );

        return restTemplate.postForObject(
                "http://localhost:8083/mcp/execute",
                request,
                Object.class
        );
    }
}