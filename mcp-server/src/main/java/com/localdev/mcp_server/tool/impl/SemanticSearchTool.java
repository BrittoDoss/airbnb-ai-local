package com.localdev.mcp_server.tool.impl;

import com.localdev.mcp_server.client.ListingClient;
import com.localdev.mcp_server.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SemanticSearchTool implements Tool {

    private final ListingClient listingClient;

    @Override
    public String getName() {
        return "semantic_search";
    }

    @Override
    public Object execute(Map<String, Object> input) {
        return listingClient.semanticSearch(input);
    }
}