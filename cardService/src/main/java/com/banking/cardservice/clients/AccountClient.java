package com.banking.cardservice.clients;

import com.banking.cardservice.dto.AccountResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "account-service")
public interface AccountClient {

    @GetMapping("/{accountNumber}")
    Optional<AccountResponse> getAccountByAccountNUmber(@PathVariable String accountNumber);
}
