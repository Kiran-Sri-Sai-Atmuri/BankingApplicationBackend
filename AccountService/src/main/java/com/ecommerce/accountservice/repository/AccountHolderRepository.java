package com.ecommerce.accountservice.repository;

import com.ecommerce.accountservice.model.AccountHolder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountHolderRepository extends JpaRepository<AccountHolder,Long> {
}
