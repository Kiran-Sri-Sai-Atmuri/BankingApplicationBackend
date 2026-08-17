package com.ecommerce.customerservice.service;

import com.ecommerce.customerservice.dto.CustomerRequest;
import com.ecommerce.customerservice.dto.CustomerResponse;
import com.ecommerce.customerservice.dto.KycRequest;
import com.ecommerce.customerservice.dto.KycResponse;
import com.ecommerce.customerservice.exceptions.CustomerNotFoundException;
import com.ecommerce.customerservice.mapping.Mapper;
import com.ecommerce.customerservice.model.Address;
import com.ecommerce.customerservice.model.Customer;
import com.ecommerce.customerservice.model.KycDocument;
import com.ecommerce.customerservice.model.KycStatus;
import com.ecommerce.customerservice.repository.AddressRepository;
import com.ecommerce.customerservice.repository.CustomerRepository;
import com.ecommerce.customerservice.repository.KycDocumentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@RequiredArgsConstructor
@Service
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final KycDocumentRepository kycDocumentRepository;
    private final Mapper map;

    @CachePut(value = "customer" , key = "#result.id()")
    public CustomerResponse addCustomer(@Valid CustomerRequest request) {
        Customer customer = map.toCustomer(request);
        customer.setKycStatus(KycStatus.PENDING);
        Customer savedCustomer = customerRepository.save(customer);

        Address address = request.address();
        savedCustomer.getAddress().add(address);
        address.setCustomer(savedCustomer);
        Address savedAddress = addressRepository.save(address);
        return map.toCustomerResponse(savedCustomer);
    }

    @CachePut(value = "customer" , key = "#result.id()")
    public CustomerResponse getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));

        return map.toCustomerResponse(customer);
    }

    @CachePut(value = "customer" , key = "#result.id()")
    public CustomerResponse updateCustomer(Long customerId, CustomerRequest request) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));
        modifyCustomer(customer,request);
        customerRepository.save(customer);
        return map.toCustomerResponse(customer);
    }

    private void modifyCustomer(Customer customer, CustomerRequest request) {
        if(request.firstName() != null)
            customer.setFirstName(request.firstName());
        if(request.lastName() != null)
            customer.setLastName(request.lastName());
        if(request.dob() != null)
            customer.setDob(request.dob());
        if(request.email() != null)
            customer.setEmail(request.email());
        if(request.nationalId() != null)
            customer.setNationalId(request.nationalId());

    }

    @CachePut(value = "customer" , key = "#customerId")
    public KycResponse addKyc(Long customerId, @Valid KycRequest kycRequest) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));
        KycDocument kycDocument = map.toKycDocument(kycRequest);
        kycDocument.setCustomer(customer);
        KycDocument savedKycDocument = kycDocumentRepository.save(kycDocument);
        customer.setKycDocument(savedKycDocument);
        customer.setKycStatus(KycStatus.VERIFIED);
        customerRepository.save(customer);
        return map.toKycResponse(savedKycDocument);
    }
}
