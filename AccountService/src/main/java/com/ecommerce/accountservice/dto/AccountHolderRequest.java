package com.ecommerce.accountservice.dto;

import com.ecommerce.accountservice.model.RelationshipType;
import jakarta.validation.constraints.NotNull;

public record AccountHolderRequest(
        @NotNull(message = "customer id should not be null")
        Long customerId,
        @NotNull(message = "Relationship type should not be null")
        RelationshipType relationshipType
) {
}
