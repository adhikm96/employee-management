package com.employee.management.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final RedisTemplate<String, String> redisTemplate;

    public void setEmpRole(String email, String role){
        redisTemplate.opsForValue().set(email, role);
    }

    public String getEmpRole(String email) {
        return redisTemplate.opsForValue().get(email);
    }

}
