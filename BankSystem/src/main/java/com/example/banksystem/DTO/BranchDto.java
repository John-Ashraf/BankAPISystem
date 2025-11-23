package com.example.banksystem.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class BranchDto {
    @NotNull(message = "branchName cannot be empty")
    private String branchName;
    @NotNull(message = "branch is required")
    @Pattern(
            regexp = "^[A-Z]{3}\\d{3}$",
            message = "Branch code must follow the pattern: 3 capital letters followed by 3 digits (e.g., ABC123)"
    )
    private String branchCode;
    private String address;
}
