package com.banking.transactionservice.dto;

import com.banking.transactionservice.model.TransactionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransactionTransferRequest(
        @NotNull(message = "sourceAccountNumber must not be null")
        String sourceAccountNumber,
        @NotNull(message = "destinationAccountNumber must not be null")
        String destinationAccountNumber,
        @NotNull(message = "amount must not be null")
        @Positive(message = "amount must be positive")
        BigDecimal amount,
        @NotNull(message = "transactionType must not be null")
        TransactionType transactionType
) {
}
