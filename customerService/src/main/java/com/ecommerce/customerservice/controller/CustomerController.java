package com.ecommerce.customerservice.controller;

import com.ecommerce.customerservice.dto.CustomerRequest;
import com.ecommerce.customerservice.dto.CustomerResponse;
import com.ecommerce.customerservice.dto.KycRequest;
import com.ecommerce.customerservice.dto.KycResponse;
import com.ecommerce.customerservice.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * POST /customers
 * GET /customers/{id}
 * PUT /customers/{id}
 * POST /customers/{id}/kyc
 */
@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    public ResponseEntity<CustomerResponse> addCustomer(@RequestBody @Valid CustomerRequest request){
        return ResponseEntity.ok(service.addCustomer(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity< CustomerResponse > getCustomerById(@PathVariable("id") Long customerId){
        return ResponseEntity.ok(service.getCustomerById(customerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity< CustomerResponse > updateCustomer(@PathVariable("id") Long customerId,@RequestBody CustomerRequest request){
        return ResponseEntity.ok(service.updateCustomer(customerId,request));
    }

    @PostMapping("/kyc/{id}")
    public ResponseEntity<KycResponse> addKyc(@PathVariable("id") Long customerId, @RequestBody @Valid KycRequest kycRequest){
        return ResponseEntity.ok(service.addKyc(customerId,kycRequest));
    }

}
