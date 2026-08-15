package com.ecommerce.accountservice.service;

import com.ecommerce.accountservice.clients.CustomerClient;
import com.ecommerce.accountservice.dto.AccountRequest;
import com.ecommerce.accountservice.dto.AccountResponse;
import com.ecommerce.accountservice.dto.CustomerResponse;
import com.ecommerce.accountservice.exceptions.AccountNotFoundException;
import com.ecommerce.accountservice.exceptions.CustomerNotFoundException;
import com.ecommerce.accountservice.mapping.Mapper;
import com.ecommerce.accountservice.model.Account;
import com.ecommerce.accountservice.model.AccountHolder;
import com.ecommerce.accountservice.model.ChangeStatus;
import com.ecommerce.accountservice.model.Status;
import com.ecommerce.accountservice.repository.AccountHolderRepository;
import com.ecommerce.accountservice.repository.AccountRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private final AccountHolderRepository accountHolderRepository;
    private final CustomerClient customerClient;
    private final Mapper map;
    Random random = new Random();
    public AccountResponse addAccount(Long customerId, @Valid AccountRequest request) {
        CustomerResponse customer = customerClient.getCustomerById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer Not Found with id : " + customerId));
        Account account = map.toAccount(request);
        account.setCustomerId(customer.id());
        account.setAccountNumber(random.nextLong(100000,9999999)+"");
        account.setBalance(BigDecimal.ZERO);
        account.setStatus(Status.ACTIVE);
        Account savedAccount = accountRepository.save(account);
        AccountHolder accountHolder = AccountHolder
                .builder()
                .customerId(customer.id())
                .relationshipType(request.relationshipType())
                .account(savedAccount)
                .build();
        AccountHolder savedAccountHolder = accountHolderRepository.save(accountHolder);
        account.setAccountHolder(savedAccountHolder);
        accountRepository.save(account);

        return map.toAccountResponse(savedAccount);
    }

    public AccountResponse getAccountByAccountNUmber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account Not found with number " + accountNumber));
        return map.toAccountResponse(account);
    }

    public List<AccountResponse> getAccountsByCustomerId(Long customerId) {
        List<Account> accounts = accountRepository.findByCustomerId(customerId);
        if(accounts == null || accounts.isEmpty())
            return List.of(AccountResponse.builder().build());

        return accounts.stream()
                .map(map::toAccountResponse)
                .toList();
    }

    public void changeStatus(String accountNumber, ChangeStatus changeStatus) {
        Account account = accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account Not found with number " + accountNumber));
        if(account != null){
            account.setStatus(changeStatus.status());
            accountRepository.save(account);
        }
    }
}
