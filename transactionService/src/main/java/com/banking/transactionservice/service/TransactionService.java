package com.banking.transactionservice.service;

import com.banking.transactionservice.clients.AccountClient;
import com.banking.transactionservice.dto.*;
import com.banking.transactionservice.exceptions.AccountNotFoundException;
import com.banking.transactionservice.exceptions.AmountNotAcceptedException;
import com.banking.transactionservice.exceptions.InsufficientAmountException;
import com.banking.transactionservice.mapping.Mapper;
import com.banking.transactionservice.model.*;
import com.banking.transactionservice.repository.LedgerEntriesRepository;
import com.banking.transactionservice.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final LedgerEntriesRepository ledgerEntriesRepository;
    private final Mapper map;
    private final AccountClient accountClient;

    public TransactionResponse deposit(TransactionDepositRequest request) {
        AccountResponse account = accountClient.getAccountByAccountNUmber(request.destinationAccountNumber()).orElseThrow(() -> new AccountNotFoundException("Account Not found with Number: " + request.destinationAccountNumber()));

        if(request.amount().compareTo(BigDecimal.ZERO) <= 0)
            throw new AmountNotAcceptedException("Amount is negative");

        BigDecimal balanceAfter = account.balance().add(request.amount());

        String transferRef = UUID.randomUUID().toString();
        Transactions transaction = Transactions.builder()
                .transactionRef(transferRef)
                .sourceAccountNumber(null)
                .destinationAccountNumber(account.accountNumber())
                .amount(request.amount())
                .transactionType(TransactionType.DEPOSIT)
                .status(Status.PENDING)
                .build();

        Transactions saveTransaction = transactionRepository.save(transaction);

        String result = accountClient.updateBalance(account.accountNumber(), balanceAfter);
        if(result.equalsIgnoreCase("success"))
            saveTransaction.setStatus(Status.SUCCESS);
        else
            saveTransaction.setStatus(Status.FAILED);
        saveTransaction = transactionRepository.save(saveTransaction);

        LedgerEntries ledgerEntries = LedgerEntries.builder()
                .accountNumber(account.accountNumber())
                .entryType(EntryType.CREDIT)
                .amount(request.amount())
                .balanceAfter(balanceAfter)
                .transactionId(saveTransaction.getId())
                .build();

        ledgerEntriesRepository.save(ledgerEntries);

        return map.toTransactionResponse(saveTransaction,balanceAfter);
    }

    public TransactionResponse withdraw(TransactionWithDrawRequest request) {
        AccountResponse account = accountClient.getAccountByAccountNUmber(request.sourceAccountNumber()).orElseThrow(() -> new AccountNotFoundException("Account Not found with Number: " + request.sourceAccountNumber()));

        if(request.amount().compareTo(BigDecimal.ZERO) <= 0)
            throw new AmountNotAcceptedException("Amount is negative");

        BigDecimal balanceAfter = account.balance().subtract(request.amount());

        if(balanceAfter.compareTo(BigDecimal.ZERO) < 0)
            throw new InsufficientAmountException("Insufficient amount in account");

        String transferRef = UUID.randomUUID().toString();
        Transactions transaction = Transactions.builder()
                .transactionRef(transferRef)
                .sourceAccountNumber(account.accountNumber())
                .destinationAccountNumber(null)
                .amount(request.amount())
                .transactionType(TransactionType.WITHDRAWAL)
                .status(Status.PENDING)
                .build();

        Transactions saveTransaction = transactionRepository.save(transaction);

        String result = accountClient.updateBalance(account.accountNumber(), balanceAfter);
        if(result.equalsIgnoreCase("success"))
            saveTransaction.setStatus(Status.SUCCESS);
        else
            saveTransaction.setStatus(Status.FAILED);
        saveTransaction = transactionRepository.save(saveTransaction);

        LedgerEntries ledgerEntries = LedgerEntries.builder()
                .accountNumber(account.accountNumber())
                .entryType(EntryType.DEBIT)
                .amount(request.amount())
                .balanceAfter(balanceAfter)
                .transactionId(saveTransaction.getId())
                .build();

        ledgerEntriesRepository.save(ledgerEntries);

        return map.toTransactionResponse(saveTransaction,balanceAfter);
    }

    public TransactionResponse transfer(TransactionTransferRequest request) {
        AccountResponse sourceAccount = accountClient.getAccountByAccountNUmber(request.sourceAccountNumber()).orElseThrow(() -> new AccountNotFoundException("Account Not found with Number: " + request.sourceAccountNumber()));
        AccountResponse destinationAccount = accountClient.getAccountByAccountNUmber(request.destinationAccountNumber()).orElseThrow(() -> new AccountNotFoundException("Account Not found with Number: " + request.destinationAccountNumber()));

        if(request.amount().compareTo(BigDecimal.ZERO) <= 0)
            throw new AmountNotAcceptedException("Amount is negative");

        BigDecimal sourceBalanceAfter = sourceAccount.balance().subtract(request.amount());
        BigDecimal destinationBalanceAfter = destinationAccount.balance().add(request.amount());

        if(sourceBalanceAfter.compareTo(BigDecimal.ZERO) < 0)
            throw new InsufficientAmountException("Insufficient amount in account");

        String transferRef = UUID.randomUUID().toString();

        Transactions transaction = Transactions.builder()
                .transactionRef(transferRef)
                .sourceAccountNumber(sourceAccount.accountNumber())
                .destinationAccountNumber(destinationAccount.accountNumber())
                .amount(request.amount())
                .transactionType(TransactionType.TRANSFER)
                .status(Status.PENDING)
                .build();
        Transactions saveTransaction = transactionRepository.save(transaction);

        String sourceResult = accountClient.updateBalance(sourceAccount.accountNumber(), sourceBalanceAfter);
        String destinationResult = accountClient.updateBalance(destinationAccount.accountNumber(), destinationBalanceAfter);
        if(sourceResult.equalsIgnoreCase("success") && destinationResult.equalsIgnoreCase("success"))
            saveTransaction.setStatus(Status.SUCCESS);
        else
            saveTransaction.setStatus(Status.FAILED);
        saveTransaction = transactionRepository.save(saveTransaction);
        LedgerEntries depositLedgerEntries = LedgerEntries.builder()
                .accountNumber(destinationAccount.accountNumber())
                .entryType(EntryType.CREDIT)
                .amount(request.amount())
                .balanceAfter(destinationBalanceAfter)
                .transactionId(saveTransaction.getId())
                .build();
        LedgerEntries withdrawLedgerEntries = LedgerEntries.builder()
                .accountNumber(sourceAccount.accountNumber())
                .entryType(EntryType.DEBIT)
                .amount(request.amount())
                .balanceAfter(sourceBalanceAfter)
                .transactionId(saveTransaction.getId())
                .build();
        ledgerEntriesRepository.save(depositLedgerEntries);
        ledgerEntriesRepository.save(withdrawLedgerEntries);
        return map.toTransactionResponse(saveTransaction,sourceBalanceAfter);
    }

    public List<LedgerResponse> getAllTransactionsByAccountId(String accountNumber) {
        List<LedgerEntries> transactions = ledgerEntriesRepository.findAllByAccountNumber(accountNumber);
        return transactions.stream()
                .map(map::toLedgerResponse)
                .toList();
    }
}
