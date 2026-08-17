package com.banking.loanservice.dto;

import com.banking.loanservice.modal.LoanType;
import com.banking.loanservice.modal.Status;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record LoanResponse(
        Long id,
        Long customerId,
        String accountNumber,
        LoanType loanType,
        BigDecimal principalAmount,
        BigDecimal interestRate,
        Integer tenureMonths,
        Status status
) {
}
