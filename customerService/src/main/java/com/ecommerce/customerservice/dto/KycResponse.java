package com.ecommerce.customerservice.dto;

import com.ecommerce.customerservice.model.DocType;
import lombok.Builder;

@Builder
public record KycResponse(
        DocType docType,
        String docNumber,
        boolean verified
) {
}
