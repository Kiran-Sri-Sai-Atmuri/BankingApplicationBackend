package com.banking.notificationservice.dto;

import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record CustomerResponse(
        Long id,
        String firstName,
        String lastName,
        LocalDate dob,
        String email,
        String phone
) {
}
