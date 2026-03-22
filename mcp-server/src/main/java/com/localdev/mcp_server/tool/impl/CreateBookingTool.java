package com.localdev.mcp_server.tool.impl;

import com.localdev.mcp_server.client.BookingClient;
import com.localdev.mcp_server.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class CreateBookingTool implements Tool {

    private final BookingClient bookingClient;

    @Override
    public String getName() {
        return "create_booking";
    }

    @Override
    public Object execute(Map<String, Object> input) {
        return bookingClient.createBooking(input);
    }
}
