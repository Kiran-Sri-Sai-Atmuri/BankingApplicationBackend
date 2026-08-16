package com.banking.transactionservice.mapping;

import com.banking.transactionservice.dto.LedgerResponse;
import com.banking.transactionservice.dto.TransactionDepositRequest;
import com.banking.transactionservice.dto.TransactionResponse;
import com.banking.transactionservice.model.LedgerEntries;
import com.banking.transactionservice.model.Transactions;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class Mapper {

    public TransactionResponse toTransactionResponse(Transactions saveTransaction, BigDecimal balanceAfter) {
        return TransactionResponse.builder()
                .transactionRef(saveTransaction.getTransactionRef())
                .sourceAccountNumber(saveTransaction.getSourceAccountNumber())
                .destinationAccountNumber(saveTransaction.getDestinationAccountNumber())
                .balanceAfter(balanceAfter)
                .transactionType(saveTransaction.getTransactionType())
                .status(saveTransaction.getStatus())
                .build();
    }

    public LedgerResponse toLedgerResponse(LedgerEntries ledgerEntries) {
        return LedgerResponse.builder()
                .id(ledgerEntries.getId())
                .accountNumber(ledgerEntries.getAccountNumber())
                .entryType(ledgerEntries.getEntryType())
                .amount(ledgerEntries.getAmount())
                .balanceAfter(ledgerEntries.getBalanceAfter())
                .createdAt(ledgerEntries.getCreatedAt())
                .build();
    }
}
