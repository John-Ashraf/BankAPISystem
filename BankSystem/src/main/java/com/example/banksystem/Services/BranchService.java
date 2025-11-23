package com.example.banksystem.Services;

import com.example.banksystem.DTO.BranchDto;
import com.example.banksystem.Models.Branch;
import com.example.banksystem.Models.User;
import com.example.banksystem.Repositories.BranchRepository;
import com.example.banksystem.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class BranchService {
    private final BranchRepository branchRepository;
    private final UserRepository userRepository;

    @Autowired
    public BranchService(BranchRepository branchRepository, UserRepository userRepository) {
        this.branchRepository = branchRepository;
        this.userRepository = userRepository;
    }

    public Branch createBranch(BranchDto request) {
        Branch branch = new Branch();
        String code = new BigInteger(40, new SecureRandom()).toString(32).toUpperCase();

        branch.setBranchCode(code);
        branch.setBranchName(request.getBranchName());
        branch.setAddress(request.getAddress());
        branchRepository.save(branch);
        return branch;
    }

    public Branch getBranchDetails(Long branchId) {
        try {
            Optional<Branch> optionalBranch = branchRepository.findById(branchId);
            if (optionalBranch.isEmpty()) {
                throw new Exception("Branch not found");
            }
            return optionalBranch.get();
        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
        return null;
    }

    public List<User> getAllUsersInBranch(Long branchId) {
        List<User> users = new ArrayList<>();
        users = userRepository.findUserBranchId(branchId);
        return users;
    }

    public List<Branch> findNearestBranch(String branchName) {
        return branchRepository.findBranchByAddressContainingIgnoreCase(branchName);

    }
}
