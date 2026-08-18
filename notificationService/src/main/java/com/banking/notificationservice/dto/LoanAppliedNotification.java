package com.banking.notificationservice.dto;

import java.math.BigDecimal;

public record LoanAppliedNotification(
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
