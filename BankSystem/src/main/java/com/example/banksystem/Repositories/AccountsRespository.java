package com.example.banksystem.Repositories;

import com.example.banksystem.Models.Account;
import com.example.banksystem.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountsRespository extends JpaRepository<Account,Long> {
    List<Account> findByUser(User user);
    List<Account> findByUserUserId(Long userId);
    Optional<Account> findByAccountNumber(String accountNumber);

    Account findAccountByAccountId(Long accountId);
}
