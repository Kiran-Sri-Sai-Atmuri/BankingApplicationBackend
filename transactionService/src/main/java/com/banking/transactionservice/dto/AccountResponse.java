package com.banking.transactionservice.dto;


import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AccountResponse(
        Long id,
        Long customerId,
        String accountNumber,
        BigDecimal balance,
        String branchCode
) {
}
