package com.banking.cardservice.dto;

import com.banking.cardservice.modal.CardType;
import com.banking.cardservice.modal.Status;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
@Builder
public record CardResponse(
        Long id,
        Long customerId,
        String cardNumber,
        String accountNumber,
        CardType cardType,
        LocalDate expiryDate,
        Integer cvv,
        Integer pin,
        BigDecimal dailyLimit,
        Status status
) {
}
