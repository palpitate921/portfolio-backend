package com.example.dpm.service;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 简单的内存 Token 服务（作品集场景足够使用）
 * 生产环境建议改用 JWT
 */
@Service
public class TokenService {

    private static final long EXPIRE_SECONDS = 8 * 60 * 60; // 8 小时

    private final Map<String, Instant> tokens = new ConcurrentHashMap<>();

    public String createToken(String username) {
        String token = UUID.randomUUID().toString().replace("-", "");
        tokens.put(token, Instant.now().plusSeconds(EXPIRE_SECONDS));
        return token;
    }

    public boolean isValid(String token) {
        if (token == null || token.isBlank()) {
            return false;
        }
        Instant expiry = tokens.get(token);
        if (expiry == null) {
            return false;
        }
        if (Instant.now().isAfter(expiry)) {
            tokens.remove(token);
            return false;
        }
        return true;
    }

    public void invalidate(String token) {
        tokens.remove(token);
    }
}
