package com.ecommerce.accountservice.dto;

import com.ecommerce.accountservice.model.AccountType;
import com.ecommerce.accountservice.model.RelationshipType;
import jakarta.validation.constraints.NotNull;

public record AccountRequest(
        @NotNull(message = "Branch code should not be null")
        String branchCode,
        @NotNull(message = "Account type should not be null")
        AccountType accountType,
        @NotNull(message = "Relationship type should not be null")
        RelationshipType relationshipType
) {
}
