package com.banking.cardservice.controller;

import com.banking.cardservice.dto.CardRequest;
import com.banking.cardservice.dto.CardResponse;
import com.banking.cardservice.dto.DailyLimitRequest;
import com.banking.cardservice.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * POST /cards/issue
 * PATCH /cards/{id}/block
 * PUT /cards/{id}/limit
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cards")
public class CardController {

    private final CardService service;

    @PostMapping("/issue")
    public ResponseEntity<CardResponse> issueCard(@RequestBody CardRequest request){
        return ResponseEntity.ok(service.issueCard(request));
    }

    @PostMapping("{id}/block")
    public ResponseEntity< CardResponse > blockCard(@PathVariable("id") String cardNumber){
        return ResponseEntity.ok(service.blockCard(cardNumber));
    }

    @PutMapping("{id}/limit")
    public ResponseEntity< CardResponse > limitCard(@PathVariable("id") String cardNumber,@RequestBody DailyLimitRequest request){
        return ResponseEntity.ok(service.limitCard(cardNumber,request));
    }
}
