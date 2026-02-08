package com.example.luckyDraw.service;

import com.example.luckyDraw.entity.UserRegistration;
import com.example.luckyDraw.repository.UserRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RegistrationService {
    private static final Logger log = LoggerFactory.getLogger(RegistrationService.class);

    private final UserRegistrationRepository repo;
    private final RedisTemplate<String, Object> redis;

    public UserRegistration register(
            String aadhar,
            String email,
            String mobile) {

        String hash = hash(aadhar);

        String key = "reg_lock:" + hash;
        // idempotent high-volume lock
        Boolean locked = redis.opsForValue().setIfAbsent("reg_lock:" + hash,
                        "1", Duration.ofMinutes(10));
        log.info("Redis lock key created = {}", key);

        if (Boolean.FALSE.equals(locked)) {
            throw new RuntimeException("Duplicate registration request");
        }

        return repo.findByAadharHash(hash)
                .orElseGet(() -> {
                    UserRegistration u = new UserRegistration();
                    u.setAadharHash(hash);
                    u.setEmail(email);
                    u.setMobile(mobile);
                    u.setCreatedAt(LocalDateTime.now());
                    return repo.save(u);
                });
    }

    private String hash(String aadhar) {
        return org.apache.commons.codec.digest.DigestUtils.sha256Hex(aadhar);
    }
}


