package com.example.banksystem.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TransactionDto {
    @NotBlank(message = "Transaction type is required")
    @Pattern(
            regexp = "DEPOSIT|WITHDRAWAL|TRANSFER",
            message = "Transaction type must be DEPOSIT, WITHDRAWAL, or TRANSFER"
    )
    private String transactionType;

    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be greater than 0")
    private Double amount;

    private Long sourceAccountId;

    private Long targetAccountId;
}
