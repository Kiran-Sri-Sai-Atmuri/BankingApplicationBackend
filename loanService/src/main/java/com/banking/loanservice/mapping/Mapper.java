package com.banking.loanservice.mapping;

import com.banking.loanservice.dto.EmiScheduleResponse;
import com.banking.loanservice.dto.LoanRequest;
import com.banking.loanservice.dto.LoanResponse;
import com.banking.loanservice.modal.EmiSchedule;
import com.banking.loanservice.modal.Loan;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class Mapper {
    public Loan toLoan(@Valid LoanRequest request) {
        return Loan.builder()
                .customerId(request.customerId())
                .accountNumber(request.accountNumber())
                .loanType(request.loanType())
                .principalAmount(request.principalAmount())
                .interestRate(request.interestRate())
                .tenureMonths(request.tenureMonths())
                .build();
    }

    public LoanResponse toLoanResponse(Loan loan) {
        return LoanResponse.builder()
                .id(loan.getId())
                .customerId(loan.getCustomerId())
                .accountNumber(loan.getAccountNumber())
                .loanType(loan.getLoanType())
                .principalAmount(loan.getPrincipalAmount())
                .interestRate(loan.getInterestRate())
                .tenureMonths(loan.getTenureMonths())
                .status(loan.getStatus())
                .build();
    }

    public EmiScheduleResponse toEmiScheduleResponse(EmiSchedule emiSchedule) {
        return EmiScheduleResponse.builder()
                .id(emiSchedule.getId())
                .installmentNo(emiSchedule.getInstallmentNo())
                .dueDate(emiSchedule.getDueDate())
                .emiAmount(emiSchedule.getEmiAmount())
                .principalComponent(emiSchedule.getPrincipalComponent())
                .interestComponent(emiSchedule.getInterestComponent())
                .paid(emiSchedule.getPaid())
                .build();
    }
}
