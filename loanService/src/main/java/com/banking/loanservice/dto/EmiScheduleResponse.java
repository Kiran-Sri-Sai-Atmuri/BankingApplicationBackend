package com.banking.loanservice.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
@Builder
public record EmiScheduleResponse(
        Long id,
        Integer installmentNo,
        LocalDate dueDate,
        BigDecimal emiAmount,
        BigDecimal principalComponent,
        BigDecimal interestComponent,
        Boolean paid
) {
}
