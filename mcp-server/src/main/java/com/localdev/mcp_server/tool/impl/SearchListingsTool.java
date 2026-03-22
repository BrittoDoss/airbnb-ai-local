package com.localdev.mcp_server.tool.impl;

import com.localdev.mcp_server.client.ListingClient;
import com.localdev.mcp_server.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SearchListingsTool implements Tool {

    private final ListingClient listingClient;

    @Override
    public String getName() {
        return "search_listings";
    }

    @Override
    public Object execute(Map<String, Object> input) {
        return listingClient.getAllListings();
    }
}