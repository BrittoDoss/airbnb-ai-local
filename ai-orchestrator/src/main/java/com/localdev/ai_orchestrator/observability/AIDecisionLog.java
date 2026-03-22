package com.localdev.ai_orchestrator.observability;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AIDecisionLog {

    private String sessionId;
    private String userMessage;
    private String llmResponse;
    private String action;
    private Object input;
    private Object result;
}