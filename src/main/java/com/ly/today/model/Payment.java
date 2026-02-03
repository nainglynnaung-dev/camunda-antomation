package com.ly.today.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    private Double amount;
    private String status; // SUCCESS, FAILED

    @Column(name = "paid_at")
    private LocalDateTime paidAt = LocalDateTime.now();

    // getters and setters
}
