package com.ecommerce.accountservice.controller;

import com.ecommerce.accountservice.dto.AccountRequest;
import com.ecommerce.accountservice.dto.AccountResponse;
import com.ecommerce.accountservice.model.ChangeStatus;
import com.ecommerce.accountservice.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * POST /accounts
 * GET /accounts/{accountNumber}
 * GET /accounts/customer/{customerId}
 * PATCH /accounts/{id}/status
 * PUT /accounts/{id}/balance
 */
@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public ResponseEntity<AccountResponse> addAccount(@RequestHeader("X-User-Id") Long customerId, @RequestBody @Valid AccountRequest request){
        return ResponseEntity.ok(service.addAccount(customerId,request));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccountByAccountNUmber(@PathVariable String accountNumber){
        return ResponseEntity.ok(service.getAccountByAccountNUmber(accountNumber));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<AccountResponse>> getAccountsByCustomerId(@PathVariable Long customerId){
        return ResponseEntity.ok(service.getAccountsByCustomerId(customerId));
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity< Void > changeStatus(@PathVariable("id") String accountNumber, @RequestBody ChangeStatus status){
        service.changeStatus(accountNumber,status);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{number}/balance")
    public ResponseEntity< String > updateBalance(@PathVariable("number") String accountNumber,@RequestBody BigDecimal amount){
        return ResponseEntity.ok(service.updateBalance(accountNumber,amount));
    }
}
