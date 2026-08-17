package com.banking.loanservice.handler;
import com.banking.loanservice.dto.ExceptionMessage;
import com.banking.loanservice.exceptions.CustomerNotFoundException;
import com.banking.loanservice.exceptions.LoanNotFoundException;
import com.banking.loanservice.exceptions.LoanCannotApplyException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ExceptionHandlingClass {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ExceptionMessage> customerError(CustomerNotFoundException e, HttpServletRequest request){

        ExceptionMessage message = new ExceptionMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Customer Not Found",
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }

    @ExceptionHandler(LoanCannotApplyException.class)
    public ResponseEntity<ExceptionMessage> loanApplyError(LoanCannotApplyException e, HttpServletRequest request){

        ExceptionMessage message = new ExceptionMessage(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                "Can't apply for Loan at this moment",
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ExceptionMessage> loanNotFountError(LoanNotFoundException e, HttpServletRequest request){

        ExceptionMessage message = new ExceptionMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Loan Not Found",
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }
}
