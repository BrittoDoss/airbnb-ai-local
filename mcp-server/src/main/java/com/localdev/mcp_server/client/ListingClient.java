package com.localdev.mcp_server.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class ListingClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public Object getAllListings() {
        return restTemplate.getForObject(
                "http://localhost:8081/listings",
                Object.class
        );
    }

    public Object semanticSearch(Map<String, Object> input) {
        return restTemplate.postForObject(
                "http://localhost:8081/listings/semantic-search",
                input,
                Object.class
        );
    }
}