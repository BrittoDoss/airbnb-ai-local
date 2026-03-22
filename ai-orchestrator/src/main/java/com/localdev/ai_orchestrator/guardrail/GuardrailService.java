package com.localdev.ai_orchestrator.guardrail;

import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class GuardrailService {

    private static final Set<String> ALLOWED_TOOLS = Set.of(
            "search_listings",
            "semantic_search",
            "create_booking"
    );

    public void validateTool(String toolName) {

        if (!ALLOWED_TOOLS.contains(toolName)) {
            throw new RuntimeException("Tool not allowed: " + toolName);
        }
    }

    public void validateInput(String toolName, Object input) {
        // for now basic validation
        // later we will enforce schema
    }
}