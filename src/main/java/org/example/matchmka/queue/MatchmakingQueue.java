package org.example.matchmka.queue;

import org.example.matchmka.model.QueueEntry;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class MatchmakingQueue {

    private static final String QUEUE_KEY = "matchmaking:queue";

    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;

    public MatchmakingQueue(RedisTemplate<String, String> redisTemplate,
                            ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public void enqueue(QueueEntry qe) {
        try {
            String json = objectMapper.writeValueAsString(qe);
            redisTemplate.opsForList().rightPush(QUEUE_KEY, json);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enqueue", e);
        }
    }

    public QueueEntry poll() {
        try {
            String json = redisTemplate.opsForList().leftPop(QUEUE_KEY);
            if (json == null) return null;
            return objectMapper.readValue(json, QueueEntry.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to dequeue", e);
        }
    }

    public long size() {
        Long size = redisTemplate.opsForList().size(QUEUE_KEY);
        return size != null ? size : 0;
    }

}
