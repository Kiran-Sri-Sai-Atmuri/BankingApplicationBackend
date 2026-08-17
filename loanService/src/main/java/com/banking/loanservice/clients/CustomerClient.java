package com.banking.loanservice.clients;

import com.banking.loanservice.dto.CustomerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "customer-service",url = "http://localhost:8081/api/customers")
public interface CustomerClient {

    @GetMapping("/{id}")
    Optional<CustomerResponse> getCustomerById(@PathVariable("id") Long customerId);
}
