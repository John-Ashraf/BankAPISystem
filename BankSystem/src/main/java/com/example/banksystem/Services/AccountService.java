package com.example.banksystem.Services;

import com.example.banksystem.DTO.AccountDto;
import com.example.banksystem.Models.Account;
import com.example.banksystem.Models.User;
import com.example.banksystem.Repositories.AccountsRespository;
import com.example.banksystem.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Optional;

@Service
public class AccountService {
    private final AccountsRespository accountsRespository;
    private final UserRepository userRepository;

    @Autowired
    public AccountService(AccountsRespository accountsRespository, UserRepository userRepository) {
        this.accountsRespository = accountsRespository;
        this.userRepository = userRepository;
    }

    public Account createAccount(AccountDto request) throws Exception {
        Optional<User> user = userRepository.findById(request.getUserId());
        if (!user.isPresent()) {
            throw new Exception("User is not Found");
        }
        String code = new BigInteger(40, new SecureRandom()).toString(32).toUpperCase();

        Account account = new Account();
        account.setBalance(request.getBalance());
        account.setAccountType(request.getAccountType());
        account.setAccountNumber(code);
        account.setUser(user.get());
        account.setBalance(request.getBalance());
        return accountsRespository.save(account);

    }

    public Account getAccountDetails(Long accountId) throws Exception {
        Optional<Account> account = accountsRespository.findById(accountId);
        if (!account.isPresent()) {
            throw new Exception("Account Not Found");
        }
        return account.get();
    }

    public Account updateAccountBalance(Long accountId, Double amount) throws Exception {
        Optional<Account> account = accountsRespository.findById(accountId);
        if (!account.isPresent()) {
            throw new Exception("The Account is not Exist");
        }
        if(account.get().getBalance() + amount<0){
            throw new Exception("Insufficient Balance");
        }
        account.get().setBalance(account.get().getBalance() + amount);
        return accountsRespository.save(account.get());
    }

}
