package com.example.luckyDraw.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment_transaction",
        indexes = @Index(name="idx_pt_winner", columnList="winner_id"))
public class PaymentTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "winner_id", nullable = false)
    private DrawWinner winner;

    @Column(name = "payment_link", nullable = false, length = 1000)
    private String paymentLink;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentTxnStatus status;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "paid_at")
    private LocalDateTime paidAt;
}

