package com.example.luckyDraw.controller;

import com.example.luckyDraw.dto.RegisterRequest;
import com.example.luckyDraw.dto.RegisterResponse;
import com.example.luckyDraw.entity.UserRegistration;
import com.example.luckyDraw.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService service;

    @PostMapping
    public RegisterResponse register(@RequestBody RegisterRequest req) {

        UserRegistration user = service.register(
                req.getAadhar(),
                req.getEmail(),
                req.getMobile()
        );

        return new RegisterResponse(
                user.getId(),
                user.getEmail(),
                user.getMobile(),
                "Registered successfully"
        );
    }
}

