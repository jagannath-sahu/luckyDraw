package com.example.luckyDraw.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterResponse {

    private Long userId;
    private String email;
    private String mobile;
    private String message;
}

