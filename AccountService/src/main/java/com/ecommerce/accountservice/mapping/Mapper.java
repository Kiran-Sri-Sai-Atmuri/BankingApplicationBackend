package com.ecommerce.accountservice.mapping;

import com.ecommerce.accountservice.dto.AccountHolderResponse;
import com.ecommerce.accountservice.dto.AccountRequest;
import com.ecommerce.accountservice.dto.AccountResponse;
import com.ecommerce.accountservice.dto.CustomerResponse;
import com.ecommerce.accountservice.model.Account;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class Mapper {
    public Account toAccount(@Valid AccountRequest request) {
        return Account
                .builder()
                .branchCode(request.branchCode())
                .accountType(request.accountType())
                .build();
    }

    public AccountResponse toAccountResponse(Account savedAccount) {
        return AccountResponse.builder()
                .id(savedAccount.getId())
                .customerId(savedAccount.getCustomerId())
                .accountNumber(savedAccount.getAccountNumber())
                .balance(savedAccount.getBalance())
                .branchCode(savedAccount.getBranchCode())
                .accountType(savedAccount.getAccountType())
                .currency(savedAccount.getCurrency())
                .relationshipType(savedAccount.getAccountHolder().getRelationshipType())
                .build();
    }
}
