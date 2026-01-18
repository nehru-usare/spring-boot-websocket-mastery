package com.realtime.websocket.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class PresenceService {

    private static final String KEY_ONLINE_USERS = "online_users";
    private final StringRedisTemplate redisTemplate;

    public void addUser(String username) {
        redisTemplate.opsForSet().add(KEY_ONLINE_USERS, username);
        log.info("User Online: {}", username);
    }

    public void removeUser(String username) {
        redisTemplate.opsForSet().remove(KEY_ONLINE_USERS, username);
        log.info("User Offline: {}", username);
    }

    public Set<String> getOnlineUsers() {
        return redisTemplate.opsForSet().members(KEY_ONLINE_USERS);
    }
}
