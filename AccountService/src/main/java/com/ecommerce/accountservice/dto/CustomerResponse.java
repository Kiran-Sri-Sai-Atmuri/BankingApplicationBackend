package com.ecommerce.accountservice.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record CustomerResponse(
        Long id,
        String keycloakId,
        String firstName,
        String lastName,
        LocalDate dob,
        String email,
        String phone
) {
}
