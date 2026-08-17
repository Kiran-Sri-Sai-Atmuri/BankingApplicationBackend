package com.banking.loanservice.repository;

import com.banking.loanservice.modal.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan,Long> {

    List<Loan> findByCustomerId(Long customerId);
}
