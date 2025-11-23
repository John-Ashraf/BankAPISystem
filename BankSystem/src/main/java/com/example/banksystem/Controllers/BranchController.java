package com.example.banksystem.Controllers;

import com.example.banksystem.DTO.BranchDto;
import com.example.banksystem.Models.Branch;
import com.example.banksystem.Models.User;
import com.example.banksystem.Services.BranchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;

    // ---------------------------------------
    // 1. CREATE NEW BRANCH
    // ---------------------------------------
    @PostMapping
    public ResponseEntity<Branch> createBranch(
            @Valid @RequestBody BranchDto branchDto
    ) {
        try {
            Branch createdBranch = branchService.createBranch(branchDto);
            return new ResponseEntity<>(createdBranch, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    // ---------------------------------------
    // 2. GET BRANCH DETAILS
    // ---------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Branch> getBranchDetails(@PathVariable Long id) {
        try {
            Branch branch = branchService.getBranchDetails(id);
            return ResponseEntity.ok(branch);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    // ---------------------------------------
    // 3. GET ALL USERS IN BRANCH
    // ---------------------------------------
    @GetMapping("/{id}/users")
    public ResponseEntity<List<User>> getBranchUsers(@PathVariable Long id) {
        try {
            List<User> users = branchService.getAllUsersInBranch(id);
            return ResponseEntity.ok(users);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
