package com.localdev.mcp_server.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class BookingClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public Object createBooking(Map<String, Object> input) {
        return restTemplate.postForObject(
                "http://localhost:8082/bookings",
                input,
                Object.class
        );
    }
}
