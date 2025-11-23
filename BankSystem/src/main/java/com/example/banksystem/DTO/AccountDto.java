package com.example.banksystem.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AccountDto {
    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @NotNull(message = "Balance is required")
    @Min(value = 0, message = "Balance cannot be negative")
    private Double balance;

    @NotBlank(message = "Account type is required")
    @Pattern(
            regexp = "SAVINGS|CHECKING",
            message = "Account type must be either 'SAVINGS' or 'CHECKING'"
    )
    private String accountType;

    @NotNull(message = "User ID is required")
    private Long userId;
}
