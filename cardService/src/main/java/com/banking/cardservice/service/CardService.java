package com.banking.cardservice.service;

import com.banking.cardservice.clients.AccountClient;
import com.banking.cardservice.dto.AccountResponse;
import com.banking.cardservice.dto.CardRequest;
import com.banking.cardservice.dto.CardResponse;
import com.banking.cardservice.dto.DailyLimitRequest;
import com.banking.cardservice.exceptions.AccountNotFoundException;
import com.banking.cardservice.exceptions.CardNotFoundException;
import com.banking.cardservice.mapping.Mapper;
import com.banking.cardservice.modal.Cards;
import com.banking.cardservice.modal.Status;
import com.banking.cardservice.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardService {

    private final PasswordEncoder passwordEncoder;
    private final Mapper map;
    private final CardRepository cardRepository;
    private final Random random = new Random();
    private final AccountClient accountClient;

    public CardResponse issueCard(CardRequest request) {
        AccountResponse account = accountClient.getAccountByAccountNUmber(request.accountNumber()).orElseThrow(() -> new AccountNotFoundException("Account Not found with Number: " + request.accountNumber()));
        Cards card = map.toCard(request);
        card.setCardNumber(UUID.randomUUID().toString());
        LocalDate now = LocalDate.now();
        card.setExpiryDate(LocalDate.of(now.getYear()+5,now.getMonth(), now.getDayOfMonth()));
        card.setCvv(random.nextInt(1000,9999));
        card.setCustomerId(account.customerId());
        card.setStatus(Status.ACTIVE);
        Cards savedCard = cardRepository.save(card);
        return map.toCardResponse(savedCard);
    }

    public CardResponse blockCard(String cardNumber) {
        Cards card = cardRepository.findByCardNumber(cardNumber).orElseThrow(() -> new CardNotFoundException("Card not found with number : " + cardNumber));
        card.setStatus(Status.BLOCKED);
        Cards saved = cardRepository.save(card);
        return map.toCardResponse(saved);
    }

    public CardResponse limitCard(String cardNumber, DailyLimitRequest request) {
        Cards card = cardRepository.findByCardNumber(cardNumber).orElseThrow(() -> new CardNotFoundException("Card not found with number : " + cardNumber));
        card.setDailyLimit(request.dailyLimit());
        Cards saved = cardRepository.save(card);
        return map.toCardResponse(saved);
    }
}
