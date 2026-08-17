package com.banking.loanservice.controller;

import com.banking.loanservice.dto.EmiScheduleResponse;
import com.banking.loanservice.dto.LoanRequest;
import com.banking.loanservice.dto.LoanResponse;
import com.banking.loanservice.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * POST /loans/apply
 * GET /loans/{id}
 * POST /loans/{id}/approve
 * GET /loans/{id}/emi-schedule
 */

@RestController
@RequestMapping("/api/v1/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/apply")
    public ResponseEntity<LoanResponse> applyLoan(@RequestBody @Valid LoanRequest request){
        return ResponseEntity.ok(loanService.applyLoan(request));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity< LoanResponse > approveLoan(@PathVariable("id")Long loanId){
        return ResponseEntity.ok(loanService.approveLoan(loanId));
    }

    @GetMapping("/{id}")
    public ResponseEntity< LoanResponse > getLoan(@PathVariable("id")Long loanId){
        return ResponseEntity.ok(loanService.getLoan(loanId));
    }

    @GetMapping("/{id}/emi-schedule")
    public ResponseEntity<List<EmiScheduleResponse>> getEmiSchedule(@PathVariable("id")Long loanId){
        return ResponseEntity.ok(loanService.getEmiSchedule(loanId));
    }

}
