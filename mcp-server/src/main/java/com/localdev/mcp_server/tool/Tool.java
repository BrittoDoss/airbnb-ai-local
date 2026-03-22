package com.localdev.mcp_server.tool;

import java.util.Map;

public interface Tool {

    String getName();

    Object execute(Map<String, Object> input);
}