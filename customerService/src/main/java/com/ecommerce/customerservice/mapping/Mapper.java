package com.ecommerce.customerservice.mapping;

import com.ecommerce.customerservice.dto.CustomerRequest;
import com.ecommerce.customerservice.dto.CustomerResponse;
import com.ecommerce.customerservice.dto.KycRequest;
import com.ecommerce.customerservice.dto.KycResponse;
import com.ecommerce.customerservice.model.Address;
import com.ecommerce.customerservice.model.Customer;
import com.ecommerce.customerservice.model.KycDocument;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class Mapper {
    public Customer toCustomer(@Valid CustomerRequest request) {
        return Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .dob(request.dob())
                .email(request.email())
                .phone(request.phone())
                .nationalId(request.nationalId())
                .build();
    }

    public CustomerResponse toCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .keycloakId(customer.getKeycloakId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .dob(customer.getDob())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .nationalId(customer.getNationalId())
                .kycDocument(customer.getKycDocument())
                .address(
                        customer.getAddress()
                )
                .build();
    }

    public KycDocument toKycDocument(@Valid KycRequest kycRequest) {
        return KycDocument.builder()
                .docType(kycRequest.docType())
                .docNumber(kycRequest.docNumber())
                .verified(kycRequest.verified())
                .build();
    }

    public KycResponse toKycResponse(KycDocument savedKycDocument) {
        return KycResponse.builder()
                .docType(savedKycDocument.getDocType())
                .docNumber(savedKycDocument.getDocNumber())
                .verified(savedKycDocument.isVerified())
                .build();
    }
}
