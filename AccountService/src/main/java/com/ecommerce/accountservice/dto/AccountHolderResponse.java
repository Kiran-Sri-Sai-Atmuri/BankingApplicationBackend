package com.ecommerce.accountservice.dto;

import com.ecommerce.accountservice.model.RelationshipType;
import lombok.Builder;

@Builder
public record AccountHolderResponse(
        String firstName,
        String lastName,
        String email,
        RelationshipType relationshipType
) {
}
