package com.ecommerce.accountservice.dto;

import com.ecommerce.accountservice.model.AccountType;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AccountRequest(
        @NotNull(message = "Branch code should not be null")
        String branchCode,
        @NotNull(message = "Account type should not be null")
        AccountType accountType,
        List<AccountHolderRequest> accountHolders

) {
}
