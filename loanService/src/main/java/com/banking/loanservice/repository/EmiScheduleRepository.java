package com.banking.loanservice.repository;

import com.banking.loanservice.modal.EmiSchedule;
import com.banking.loanservice.modal.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmiScheduleRepository extends JpaRepository<EmiSchedule,Long> {
    List<EmiSchedule> findByLoan(Loan loan);
}

