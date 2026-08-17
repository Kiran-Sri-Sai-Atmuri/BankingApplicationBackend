package com.banking.loanservice.dto;

import com.banking.loanservice.modal.LoanType;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record LoanRequest(
        @NotNull(message = "Customer Id should not be null")
        Long customerId,
        @NotNull(message = "Account Number should not be null")
        String accountNumber,
        @NotNull(message = "Loan Type should not be null")
        LoanType loanType,
        @NotNull(message = "Principle amount should not be null")
        BigDecimal principalAmount,
        @NotNull(message = "InterestRate should not be null")
        BigDecimal interestRate,
        @NotNull(message = "tenure should not be null")
        Integer tenureMonths
) {
}
