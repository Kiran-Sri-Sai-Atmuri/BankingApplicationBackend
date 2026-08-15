package com.ecommerce.accountservice.dto;


import com.ecommerce.accountservice.model.AccountMode;
import com.ecommerce.accountservice.model.AccountType;
import com.ecommerce.accountservice.model.Currency;
import com.ecommerce.accountservice.model.RelationshipType;
import lombok.Builder;

import java.math.BigDecimal;
@Builder
public record AccountResponse(
        Long id,
        Long customerId,
        String accountNumber,
        AccountMode accountMode,
        BigDecimal balance,
        String branchCode,
        AccountType accountType,
        Currency currency
) {
}
