package com.example.banksystem.Repositories;

import com.example.banksystem.Models.Account;
import com.example.banksystem.Models.Transaction;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    List<Transaction> findTransactionsByTransactionId(Long transactionId);

    List<Transaction> findTransactionsBySourceAccount(Account sourceAccount);
    List<Transaction> findTransactionsByTargetAccount(Account targetAccount);
   // List<Transaction> findTransactionsByTimestampBetweenAndTransactionType(Account sourceAccount, Account targetAccount);
    List<Transaction> findTransactionsByTimestampBetweenAndTransactionType(LocalDateTime startDate, LocalDateTime endDate, String type);
}
