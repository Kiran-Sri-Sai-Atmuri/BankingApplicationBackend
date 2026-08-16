package com.banking.transactionservice.controller;
/**
 * POST /transactions/deposit
 * POST /transactions/withdraw
 * POST /transactions/transfer
 * GET /transactions/account/{accountId}
 */

import com.banking.transactionservice.dto.*;
import com.banking.transactionservice.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponse> deposit(@RequestBody TransactionDepositRequest request){
        return ResponseEntity.ok(service.deposit(request));
    }

    @PostMapping("/withdraw")
    public ResponseEntity< TransactionResponse > withdraw(@RequestBody TransactionWithDrawRequest request){
        return ResponseEntity.ok(service.withdraw(request));
    }

    @PostMapping("/transfer")
    public ResponseEntity< TransactionResponse > transfer(@RequestBody TransactionTransferRequest request){
        return ResponseEntity.ok(service.transfer(request));
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<LedgerResponse>> getAllTransactionsByAccountId(@PathVariable String accountNumber){
        return ResponseEntity.ok(service.getAllTransactionsByAccountId(accountNumber));
    }

}
