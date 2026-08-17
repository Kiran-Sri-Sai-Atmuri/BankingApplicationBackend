package com.banking.loanservice.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
        Long id,
        String firstName,
        String lastName
) {
}
