package com.banking.cardservice.mapping;

import com.banking.cardservice.dto.CardRequest;
import com.banking.cardservice.dto.CardResponse;
import com.banking.cardservice.modal.Cards;
import org.springframework.stereotype.Service;

@Service
public class Mapper {
    public Cards toCard(CardRequest request) {
        return Cards.builder()
                .accountNumber(request.accountNumber())
                .cardType(request.cardType())
                .pin(request.pin())
                .dailyLimit(request.dailyLimit())
                .build();
    }

    public CardResponse toCardResponse(Cards savedCard) {
        return CardResponse.builder()
                .id(savedCard.getId())
                .customerId(savedCard.getCustomerId())
                .cardNumber(savedCard.getCardNumber())
                .accountNumber(savedCard.getAccountNumber())
                .cardType(savedCard.getCardType())
                .expiryDate(savedCard.getExpiryDate())
                .cvv(savedCard.getCvv())
                .pin(savedCard.getPin())
                .dailyLimit(savedCard.getDailyLimit())
                .status(savedCard.getStatus())
                .build();
    }
}
