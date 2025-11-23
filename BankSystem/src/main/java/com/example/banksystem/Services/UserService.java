package com.example.banksystem.Services;

import com.example.banksystem.DTO.UserDto;
import com.example.banksystem.Models.Account;
import com.example.banksystem.Models.Branch;
import com.example.banksystem.Models.User;
import com.example.banksystem.Repositories.AccountsRespository;
import com.example.banksystem.Repositories.BranchRepository;
import com.example.banksystem.Repositories.UserRepository;
import jdk.jshell.spi.ExecutionControl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.security.InvalidKeyException;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BranchRepository branchRepository;
    private final AccountsRespository accountsRespository;

    @Autowired
    public UserService(UserRepository userRepository, BranchRepository branchRepository, AccountsRespository accountsRespository) {
        this.userRepository = userRepository;
        this.branchRepository = branchRepository;
        this.accountsRespository = accountsRespository;

    }

    public User createUser(UserDto userDto) throws Exception {
        if (userRepository.findByEmail(userDto.getEmail()).isPresent()) {
            throw new Exception("Email already exists");
        }
        User user = new User();
        user.setEmail(userDto.getEmail());
        user.setName(userDto.getName());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setAddress(userDto.getAddress());
        User res = userRepository.save(user);
        return res;

    }

    public User getUserDetails(Long userId) throws Exception {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            return user.get();
        }
        throw new Exception("User is Not Found");
    }

    public User linkUserToBranch(Long userId, String branchName) throws Exception {
        Optional<User> user = userRepository.findById(userId);
        Optional<Branch> branch = branchRepository.findBranchByBranchName(branchName);
        if (user.isPresent() && branch.isPresent()) {
            user.get().setBranch(branch.get());
            userRepository.save(user.get());
        } else {
            throw new Exception("User is Not Found And Branch");
        }
        return user.get();
    }

    public List<Account> getUserAccounts(Long userId) throws Exception {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent()) {
            throw new Exception("User is Not Found");
        }
        return user.get().getAccounts();

    }


}
