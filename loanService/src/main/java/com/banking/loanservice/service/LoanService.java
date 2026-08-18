package com.banking.loanservice.service;

import com.banking.loanservice.clients.AccountClient;
import com.banking.loanservice.clients.CustomerClient;
import com.banking.loanservice.dto.CustomerResponse;
import com.banking.loanservice.dto.EmiScheduleResponse;
import com.banking.loanservice.dto.LoanRequest;
import com.banking.loanservice.dto.LoanResponse;
import com.banking.loanservice.exceptions.CustomerNotFoundException;
import com.banking.loanservice.exceptions.LoanNotFoundException;
import com.banking.loanservice.exceptions.LoanCannotApplyException;
import com.banking.loanservice.mapping.Mapper;
import com.banking.loanservice.modal.EmiSchedule;
import com.banking.loanservice.modal.Loan;
import com.banking.loanservice.modal.Status;
import com.banking.loanservice.repository.EmiScheduleRepository;
import com.banking.loanservice.repository.LoanRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoanService {

    private final AccountClient accountClient;
    private final CustomerClient customerClient;
    private final LoanRepository loanRepository;
    private final EmiScheduleRepository emiScheduleRepository;
    private final Mapper map;
    private final KafkaTemplate<String,LoanResponse> kafkaTemplate;


    public LoanResponse applyLoan(@Valid LoanRequest request) {
        CustomerResponse customer = customerClient.getCustomerById(request.customerId()).orElseThrow(() -> new CustomerNotFoundException("Customer NOt Found with Id: " + request.customerId()));
        List<Loan> loans = loanRepository.findByCustomerId(customer.id());
        if(!loans.isEmpty()){
            long count = loans.stream()
                    .filter(l -> l.getLoanType() == request.loanType() && (l.getStatus().equals(Status.ACTIVE) || l.getStatus().equals(Status.APPLIED) || l.getStatus().equals(Status.APPROVED)))
                    .count();
            System.out.println(count);
            if(count!=0){
                throw new LoanCannotApplyException("Customer has already taken loan with "+request.loanType());
            }

        }
        Loan loan = map.toLoan(request);
        loan.setStatus(Status.APPLIED);
        Loan savedLoan = loanRepository.save(loan);

        LoanResponse loanResponse = map.toLoanResponse(savedLoan);
        kafkaTemplate.send("loan-applied",loanResponse.id().toString(),loanResponse);
        log.info("Loan Applied Notification sent to customer with id : {}",loanResponse.customerId());
        return loanResponse;
    }

    public LoanResponse approveLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new LoanNotFoundException("Loan not found with id: " + loanId));
        loan.setStatus(Status.APPROVED);
        Loan savedLoan = loanRepository.save(loan);
        LoanResponse loanResponse = map.toLoanResponse(savedLoan);
        kafkaTemplate.send("loan-approved",loanResponse.id().toString(),loanResponse);
        log.info("Loan Approved Notification sent to customer with id : {}",loanResponse.customerId());
        return loanResponse;
    }

    public LoanResponse getLoan(Long loanId) {
        return map.toLoanResponse(loanRepository.findById(loanId).orElseThrow(() -> new LoanNotFoundException("Loan not found with id: " + loanId)));
    }

    public List<EmiScheduleResponse> getEmiSchedule(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new LoanNotFoundException("Loan not found with id: " + loanId));
        List<EmiSchedule> emiSchedule = emiScheduleRepository.findByLoan(loan);
        return emiSchedule.stream()
                .map(map::toEmiScheduleResponse)
                .toList();
    }
}
