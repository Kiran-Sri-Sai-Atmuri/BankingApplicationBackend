package com.banking.cardservice.dto;

import com.banking.cardservice.modal.CardType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.math.BigDecimal;

public record CardRequest(
        String accountNumber,
        CardType cardType,
        Integer pin,
        BigDecimal dailyLimit
) {
}
