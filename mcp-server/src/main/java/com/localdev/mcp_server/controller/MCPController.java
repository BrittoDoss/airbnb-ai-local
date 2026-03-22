package com.localdev.mcp_server.controller;

import com.localdev.mcp_server.model.ToolRequest;
import com.localdev.mcp_server.model.ToolResponse;
import com.localdev.mcp_server.service.ToolExecutionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mcp")
@RequiredArgsConstructor
public class MCPController {

    private final ToolExecutionService service;

    @PostMapping("/execute")
    public ToolResponse execute(@RequestBody ToolRequest request) {
        return service.execute(request);
    }
}