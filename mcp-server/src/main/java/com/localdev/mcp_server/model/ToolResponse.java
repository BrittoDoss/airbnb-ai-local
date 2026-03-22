package com.localdev.mcp_server.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ToolResponse {
    private String status;
    private Object data;
}