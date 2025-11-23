package com.example.banksystem.Repositories;

import com.example.banksystem.Models.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface BranchRepository extends JpaRepository<Branch,Long> {
    Optional<Branch> findBranchByBranchCode(String branchCode);
    List<Branch> findBranchByAddressContainingIgnoreCase(String address);
    Optional<Branch> findBranchByBranchName(String branchName);
}
