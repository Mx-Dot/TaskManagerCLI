package me.mason.jelloapi.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class TokenBlacklistService {

    private final String PREFIX_KEY = "blacklist:access:";
    private final StringRedisTemplate redisTemplate;

    public TokenBlacklistService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void blacklist(String token, Instant expiresAt) {
        final Instant now = Instant.now();

        if (expiresAt.isBefore(now)) return;

        final Duration ttl = Duration.between(now, expiresAt);
        final String key = PREFIX_KEY + token;

        redisTemplate.opsForValue().set(key, token, ttl);
    }

    public boolean isTokenBlacklisted(String token) {
        return redisTemplate.hasKey(PREFIX_KEY + token);
    }
}
