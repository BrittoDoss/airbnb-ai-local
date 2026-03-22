package com.localdev.ai_orchestrator.memory;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class ConversationContext {
    private List<Map<String, Object>> lastListings;
}