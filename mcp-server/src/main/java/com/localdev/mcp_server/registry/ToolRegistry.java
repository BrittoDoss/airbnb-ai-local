package com.localdev.mcp_server.registry;

import com.localdev.mcp_server.tool.Tool;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class ToolRegistry {

    private final List<Tool> tools;

    private final Map<String, Tool> toolMap = new HashMap<>();

    @PostConstruct
    public void init() {
        for (Tool tool : tools) {
            toolMap.put(tool.getName(), tool);
        }
    }

    public Tool getTool(String name) {
        return toolMap.get(name);
    }
}