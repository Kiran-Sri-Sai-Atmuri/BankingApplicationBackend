package com.ecommerce.accountservice.service;

import com.ecommerce.accountservice.clients.CustomerClient;
import com.ecommerce.accountservice.dto.AccountHolderRequest;
import com.ecommerce.accountservice.dto.AccountRequest;
import com.ecommerce.accountservice.dto.AccountResponse;
import com.ecommerce.accountservice.dto.CustomerResponse;
import com.ecommerce.accountservice.exceptions.AccountNotFoundException;
import com.ecommerce.accountservice.exceptions.BusinessException;
import com.ecommerce.accountservice.exceptions.CustomerNotFoundException;
import com.ecommerce.accountservice.mapping.Mapper;
import com.ecommerce.accountservice.model.*;
import com.ecommerce.accountservice.repository.AccountHolderRepository;
import com.ecommerce.accountservice.repository.AccountRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private final AccountHolderRepository accountHolderRepository;
    private final CustomerClient customerClient;
    private final Mapper map;
    Random random = new Random();

    @CircuitBreaker(name = "customer-service",fallbackMethod = "circuitBreakerFallbackCustomerService")
//    @Retry(name = "customer-service",fallbackMethod = "circuitBreakerFallbackCustomerService")
//    @RateLimiter(name = "customer-service",fallbackMethod = "circuitBreakerFallbackCustomerService")
    public AccountResponse addAccount(Long customerId, @Valid AccountRequest request) {
        int count = 0;
        CustomerResponse primaryAccountHolder = null;
        List<CustomerResponse> customers = new ArrayList<>();
        for(AccountHolderRequest accountHolderRequest : request.accountHolders()){
            CustomerResponse customer = customerClient.getCustomerById(accountHolderRequest.customerId()).orElseThrow(() -> new CustomerNotFoundException("Customer Not Found with id: " + accountHolderRequest.customerId()));
            if(accountHolderRequest.relationshipType() == RelationshipType.PRIMARY){
                if(count != 1){
                    primaryAccountHolder = customer;
                    count++;
                } else {
                    throw new BusinessException("Account must have only one PRIMARY customer");
                }
            }
            else{
                customers.add(customer);
            }
        }
        if(primaryAccountHolder == null){
            throw new BusinessException("Account must have at least one PRIMARY customer");
        }
        Account account = map.toAccount(request);
        account.setCustomerId(primaryAccountHolder.id());
        account.setAccountNumber(random.nextLong(1000000,9999999)+"");
        account.setBalance(BigDecimal.ZERO);
        account.setStatus(Status.ACTIVE);
        if(customers.isEmpty())
            account.setAccountMode(AccountMode.REGULAR);
        else
            account.setAccountMode(AccountMode.JOINT);
        Account savedAccount = accountRepository.save(account);

        AccountHolder primaryHolder = AccountHolder.builder()
                .customerId(primaryAccountHolder.id())
                .relationshipType(RelationshipType.PRIMARY)
                .account(savedAccount)
                .build();
        AccountHolder savedPrimaryHolder = accountHolderRepository.save(primaryHolder);
        account.getAccountHolder().add(savedPrimaryHolder);

        for (CustomerResponse customer : customers){
            AccountHolder accountHolder = AccountHolder.builder()
                    .customerId(customer.id())
                    .relationshipType(RelationshipType.JOINT)
                    .account(savedAccount)
                    .build();
            AccountHolder savedAccountHolder = accountHolderRepository.save(accountHolder);
            account.getAccountHolder().add(savedAccountHolder);

        }

        accountRepository.save(savedAccount);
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

    @Transactional
    public String updateBalance(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account Not found with number " + accountNumber));
        if(amount.compareTo(BigDecimal.ZERO) < 0)
            return "failed";
        account.setBalance(amount);
        accountRepository.save(account);
        return "success";
    }

    public AccountResponse circuitBreakerFallbackCustomerService(Long customerId, AccountRequest request, Exception exception){
        System.out.println("Customer service is unavailable at this moment");
        return null;
    }
}
