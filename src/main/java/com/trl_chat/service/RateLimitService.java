package com.trl_chat.service;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimitService {

    // Thread-safe map: user/IP-ku oru bucket
    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    // 🌐 API limit: 30 requests per minute (per IP)
    public boolean tryConsumeApi(String key) {
        Bucket bucket = buckets.computeIfAbsent("api:" + key,
                k -> Bucket.builder()
                        .addLimit(Bandwidth.builder()
                                .capacity(30)
                                .refillGreedy(30, Duration.ofMinutes(1))
                                .build())
                        .build());
        return bucket.tryConsume(1);
    }

    // 💬 Chat limit: 5 messages per 10 seconds (per user) — spam control
    public boolean tryConsumeChat(String key) {
        Bucket bucket = buckets.computeIfAbsent("chat:" + key,
                k -> Bucket.builder()
                        .addLimit(Bandwidth.builder()
                                .capacity(5)
                                .refillGreedy(5, Duration.ofSeconds(10))
                                .build())
                        .build());
        return bucket.tryConsume(1);
    }
}