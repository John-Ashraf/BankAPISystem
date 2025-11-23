package com.example.banksystem.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue()
    private  Long accountId;
    @Column(nullable = false,unique = true)
    private String accountNumber;
    @Column(nullable = false)
    private Double balance=0.0;
    @Column(nullable = false)
    private String accountType;

    // relations
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;


    @OneToMany(mappedBy = "sourceAccount")
    private List<Transaction> inTransactions;

    @OneToMany(mappedBy = "targetAccount")
    private List<Transaction> outTransactions2;


}
