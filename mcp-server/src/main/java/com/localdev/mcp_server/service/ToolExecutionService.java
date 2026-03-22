package com.localdev.mcp_server.service;

import com.localdev.mcp_server.model.ToolRequest;
import com.localdev.mcp_server.model.ToolResponse;
import com.localdev.mcp_server.registry.ToolRegistry;
import com.localdev.mcp_server.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ToolExecutionService {

    private final ToolRegistry registry;

    public ToolResponse execute(ToolRequest request) {

        Tool tool = registry.getTool(request.getToolName());

        if (tool == null) {
            return new ToolResponse("error", "Unknown tool");
        }

        Object result = tool.execute(request.getInput());

        return new ToolResponse("success", result);
    }
}