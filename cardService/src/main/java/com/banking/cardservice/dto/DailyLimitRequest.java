package com.banking.cardservice.dto;

import java.math.BigDecimal;

public record DailyLimitRequest(
        BigDecimal dailyLimit
) {
}
