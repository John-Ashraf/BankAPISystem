package com.example.banksystem.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Transactions")
public class Transaction {
    @Id
    @GeneratedValue
    private Long transactionId;

    @NotNull
    @Column(nullable = false)
    private String transactionType;
    @NotNull
    @Positive(message = "Amount must be positive")
    @Column(nullable = false)
    private Double amount;
    @NotNull
    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;
    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_account_id",nullable = true)
    private Account sourceAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_account_id",nullable = true)
    private Account targetAccount;

}
