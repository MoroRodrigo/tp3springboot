package com.rodrigomoro.tp3springboot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final RedisTemplate<String,String>
            redisTemplate;

    public String gerarToken(Long alunoId) {

        String token =
                UUID.randomUUID().toString();

        redisTemplate.opsForValue().set(
                token,
                alunoId.toString(),
                5,
                TimeUnit.MINUTES
        );

        return token;
    }

    public boolean validarToken(
            String token) {

        return redisTemplate
                .opsForValue()
                .get(token) != null;
    }
}
