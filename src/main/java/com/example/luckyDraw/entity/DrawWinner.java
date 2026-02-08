package com.example.luckyDraw.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "draw_winner",
        indexes = {
                @Index(name="idx_dw_draw", columnList="draw_id"),
                @Index(name="idx_dw_user", columnList="user_id"),
                @Index(name="idx_dw_payment_status", columnList="payment_status")
        })
public class DrawWinner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "draw_id", nullable = false)
    private LuckyDrawEvent draw;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserRegistration user;

    @Column(name = "allocation_sequence", nullable = false)
    private Integer allocationSequence;

    @Column(name = "selected_at", nullable = false)
    private LocalDateTime selectedAt;

    @Column(name = "payment_deadline", nullable = false)
    private LocalDateTime paymentDeadline;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false)
    private PaymentStatus paymentStatus;
}

