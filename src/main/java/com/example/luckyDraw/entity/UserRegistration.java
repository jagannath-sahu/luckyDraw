package com.example.luckyDraw.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_registration",
        indexes = @Index(name="idx_user_aadhar_hash", columnList="aadhar_hash"),
        uniqueConstraints = @UniqueConstraint(columnNames="aadhar_hash"))
public class UserRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;

    @Getter
    @Setter
    @Column(name="aadhar_hash", nullable=false, length=128)
    private String aadharHash;

    @Getter
    @Setter
    private String email;

    @Getter
    @Setter
    private String mobile;

    @Getter
    @Setter
    private LocalDateTime createdAt = LocalDateTime.now();
}

