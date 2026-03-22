package com.localdev.mcp_server.model;

import lombok.Data;
import java.util.Map;

@Data
public class ToolRequest {
    private String toolName;
    private Map<String, Object> input;
}