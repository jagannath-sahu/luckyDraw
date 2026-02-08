package com.example.luckyDraw.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lucky_draw_event",
        indexes = @Index(name = "idx_draw_status", columnList = "status"))
public class LuckyDrawEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "draw_time", nullable = false)
    private LocalDateTime drawTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DrawStatus status;

    @Column(name = "winner_count", nullable = false)
    private Integer winnerCount;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    // optional reverse mapping (not required but useful)

    @OneToMany(mappedBy = "draw")
    private List<DrawParticipant> participants;

    @OneToMany(mappedBy = "draw")
    private List<DrawWinner> winners;
}

