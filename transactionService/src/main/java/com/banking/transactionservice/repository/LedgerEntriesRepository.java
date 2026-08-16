package com.banking.transactionservice.repository;

import com.banking.transactionservice.model.LedgerEntries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LedgerEntriesRepository extends JpaRepository<LedgerEntries,Long> {
    List<LedgerEntries> findAllByAccountNumber(String accountNumber);
}
