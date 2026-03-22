package com.localdev.ai_orchestrator.memory;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class MemoryService {

    private final StringRedisTemplate redisTemplate;
    private final tools.jackson.databind.ObjectMapper objectMapper = new ObjectMapper();

    public ConversationContext get(String sessionId) {

        try {
            String json = redisTemplate.opsForValue().get(sessionId);

            if (json != null) {
                return objectMapper.readValue(json, ConversationContext.class);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ConversationContext();
    }

    public void save(String sessionId, ConversationContext context) {

        try {
            String json = objectMapper.writeValueAsString(context);
            redisTemplate.opsForValue().set(sessionId, json, Duration.ofHours(1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}