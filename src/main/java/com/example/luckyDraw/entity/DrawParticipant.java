package com.example.luckyDraw.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="draw_participant",
        uniqueConstraints=@UniqueConstraint(columnNames={"draw_id","user_id"}))
public class DrawParticipant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "draw_id", nullable = false)
    @Setter
    private LuckyDrawEvent draw;

    @ManyToOne
    @JoinColumn(name="user_id")
    @Setter
    private UserRegistration user;

    @Setter
    private boolean eligible = true;

    @Setter
    private LocalDateTime createdAt = LocalDateTime.now();
}

