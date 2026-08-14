package com.ecommerce.customerservice.dto;

import com.ecommerce.customerservice.model.Address;
import com.ecommerce.customerservice.model.KycDocument;
import lombok.Builder;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Builder
public record CustomerResponse(
        Long id,
        String keycloakId,
        String firstName,
        String lastName,
        LocalDate dob,
        String email,
        String phone,
        String nationalId,
        KycDocument kycDocument,
        List<Address> address
) {
}
