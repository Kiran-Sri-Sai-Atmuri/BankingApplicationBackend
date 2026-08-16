package com.banking.cardservice.clients;

import com.banking.cardservice.dto.AccountResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "account-service" , url = "http://localhost:8082/api/v1/accounts")
public interface AccountClient {

    @GetMapping("/{accountNumber}")
    Optional<AccountResponse> getAccountByAccountNUmber(@PathVariable String accountNumber);
}
