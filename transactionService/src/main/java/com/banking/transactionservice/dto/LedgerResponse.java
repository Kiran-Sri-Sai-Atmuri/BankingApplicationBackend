package com.banking.transactionservice.dto;

import com.banking.transactionservice.model.EntryType;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Builder
public record LedgerResponse(
        Long id,
        String accountNumber,
        EntryType entryType,
        BigDecimal amount,
        BigDecimal balanceAfter,
        LocalDateTime createdAt
){
        }
