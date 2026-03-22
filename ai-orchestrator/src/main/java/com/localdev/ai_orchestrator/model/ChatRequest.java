package com.localdev.ai_orchestrator.model;

import lombok.Data;

@Data
public class ChatRequest {
    private String message;
    private String sessionId; // NEW
}