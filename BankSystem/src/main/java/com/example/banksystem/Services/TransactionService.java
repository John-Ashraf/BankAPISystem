package com.example.banksystem.Services;

import com.example.banksystem.DTO.TransactionDto;
import com.example.banksystem.Models.Account;
import com.example.banksystem.Models.Transaction;
import com.example.banksystem.Repositories.AccountsRespository;
import com.example.banksystem.Repositories.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    private TransactionRepository transactionRepository;
    private AccountsRespository accountsRespository;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository, AccountsRespository accountsRespository) {
        this.transactionRepository = transactionRepository;
        this.accountsRespository = accountsRespository;
    }

    @Transactional
    public void makeTransaction(TransactionDto transactionDto) throws Exception {
        Transaction transaction = new Transaction();
        transactionDto.setTransactionType(transactionDto.getTransactionType().toUpperCase());
        String transactionType = transactionDto.getTransactionType();
        if (transactionType.equals("DEPOSIT")) {
            handleDeposit(transactionDto);
        } else if (transactionType.equals("WITHDRAWAL")) {
            handleWithdrawal(transactionDto);

        } else if (transactionType.equals("TRANSFER")) {
            handleTransfer(transactionDto);

        } else {
            throw new Exception("invalid transaction type");
        }
    }

    private Transaction handleTransfer(TransactionDto transactionDto) {

        Long sourceId = transactionDto.getSourceAccountId();
        Long targetId = transactionDto.getTargetAccountId();
        Double amount = transactionDto.getAmount();

        // 1. Validate both account IDs exist
        Account sourceAccount = accountsRespository.findById(sourceId)
                .orElseThrow(() -> new RuntimeException("Source account not found"));

        Account targetAccount = accountsRespository.findById(targetId)
                .orElseThrow(() -> new RuntimeException("Target account not found"));

        // 2. Ensure source and target are not the same
        if (sourceId.equals(targetId)) {
            throw new RuntimeException("Source and target accounts cannot be the same");
        }

        // 3. Check sufficient balance
        if (sourceAccount.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance in source account");
        }

        // 4. Perform transfer (deduct + add)
        sourceAccount.setBalance(sourceAccount.getBalance() - amount);
        targetAccount.setBalance(targetAccount.getBalance() + amount);

        // 5. Save updated accounts
        accountsRespository.save(sourceAccount);
        accountsRespository.save(targetAccount);

        // 6. Log transaction in DB
        Transaction transaction = new Transaction();
        transaction.setTransactionType(transactionDto.getTransactionType().toUpperCase());
        transaction.setAmount(amount);
        transaction.setSourceAccount(sourceAccount);
        transaction.setTargetAccount(targetAccount);

        return transactionRepository.save(transaction);
    }


    private Transaction handleWithdrawal(TransactionDto transactionDto) throws Exception {
        Optional<Account> sourceAccount = Optional.ofNullable(accountsRespository.findAccountByAccountId(transactionDto.getSourceAccountId()));
        if (sourceAccount.isEmpty()) {
            throw new Exception("Invalid BankAccount");
        }
        if (sourceAccount.get().getBalance() - transactionDto.getAmount() < 0) {
            throw new Exception("Insufficient Balance");
        }
        sourceAccount.get().setBalance(sourceAccount.get().getBalance() - transactionDto.getAmount());
        accountsRespository.save(sourceAccount.get());
        Transaction transaction = new Transaction();
        transaction.setTransactionType(transactionDto.getTransactionType().toUpperCase());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setSourceAccount(sourceAccount.get());
        return transactionRepository.save(transaction);

    }

    private Transaction handleDeposit(TransactionDto transactionDto) throws Exception {

        Optional<Account> targetaccount = Optional.ofNullable(accountsRespository.
                findAccountByAccountId(transactionDto.getTargetAccountId()));
        if (targetaccount.isPresent()) {
            targetaccount.get().setBalance(targetaccount.get().getBalance() + transactionDto.getAmount());
            accountsRespository.save(targetaccount.get());
            Transaction newTransaction = new Transaction();
            newTransaction.setTransactionType(transactionDto.getTransactionType().toUpperCase());
            newTransaction.setAmount(transactionDto.getAmount());
            newTransaction.setTargetAccount(targetaccount.get());
            return transactionRepository.save(newTransaction);


        } else {
            throw new Exception("Invalid Account Id");
        }


    }

    public List<Transaction> getAccountTransactions(Long accountId) throws Exception {
        Optional<Account> sourceAccount = Optional.ofNullable(accountsRespository.findAccountByAccountId(accountId));
        if (sourceAccount.isEmpty()) {
            throw new Exception("Invalid Account Id");
        }
        List<Transaction> transactions = new ArrayList<>();
        transactions = transactionRepository.findTransactionsByTransactionId(accountId);
        return transactions;
    }

    public List<Transaction> getAccountTransactions(LocalDateTime start, LocalDateTime end, String type) throws Exception {
        return transactionRepository.findTransactionsByTimestampBetweenAndTransactionType(start, end, type);

    }
}
