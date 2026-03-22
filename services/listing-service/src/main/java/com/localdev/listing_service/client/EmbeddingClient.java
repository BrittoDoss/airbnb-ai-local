package com.localdev.listing_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
public class EmbeddingClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @SuppressWarnings("unchecked")
    public List<Double> embed(String text) {
        Map<String, Object> body = Map.of(
                "model", "nomic-embed-text",
                "prompt", text
        );

        Map<String, Object> response = restTemplate.postForObject(
                "http://localhost:11434/api/embeddings",
                body,
                Map.class
        );

        if (response == null || response.get("embedding") == null) {
            throw new RuntimeException("Embedding response is empty");
        }

        return (List<Double>) response.get("embedding");
    }
}
