package com.ecommerce.customerservice.dto;

import com.ecommerce.customerservice.model.DocType;
import jakarta.validation.constraints.NotNull;

public record KycRequest(
        @NotNull(message = "Document Type must not be null")
        DocType docType,
        @NotNull(message = "Document Number must not be null")
        String docNumber,
        boolean verified
) {
}
