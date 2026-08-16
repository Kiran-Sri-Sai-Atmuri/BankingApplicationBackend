package com.banking.transactionservice.clients;

import com.banking.transactionservice.dto.AccountResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.util.Optional;

@FeignClient(name = "account-service",url = "http://localhost:8082/api/v1/accounts")
public interface AccountClient {
    @GetMapping("/{accountNumber}")
    Optional<AccountResponse> getAccountByAccountNUmber(@PathVariable String accountNumber);

    @PutMapping("/{number}/balance")
    String updateBalance(@PathVariable("number") String accountNumber,@RequestBody BigDecimal amount);
}
