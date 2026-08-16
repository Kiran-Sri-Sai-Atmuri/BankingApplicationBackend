package com.banking.transactionservice.dto;

import com.banking.transactionservice.model.Status;
import com.banking.transactionservice.model.TransactionType;
import lombok.Builder;

import java.math.BigDecimal;
@Builder
public record TransactionResponse(
        String transactionRef,
        String sourceAccountNumber,
        String destinationAccountNumber,
        BigDecimal balanceAfter,
        TransactionType transactionType,
        Status status
) {
}
