package com.example.luckyDraw.controller;

import com.example.luckyDraw.dto.DrawEnrollRequest;
import com.example.luckyDraw.service.DrawEnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/draw")
@RequiredArgsConstructor
public class DrawEnrollmentController {

    private final DrawEnrollmentService service;

    @PostMapping("/enroll")
    public ResponseEntity<?> enroll(@RequestBody DrawEnrollRequest req) {
        service.enroll(req);
        return ResponseEntity.ok("Enrolled successfully");
    }
}

