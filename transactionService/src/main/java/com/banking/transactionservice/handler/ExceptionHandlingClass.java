package com.banking.transactionservice.handler;

import com.banking.transactionservice.dto.ExceptionMessage;
import com.banking.transactionservice.exceptions.AccountNotFoundException;
import com.banking.transactionservice.exceptions.AmountNotAcceptedException;
import com.banking.transactionservice.exceptions.InsufficientAmountException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ExceptionHandlingClass {

    @ExceptionHandler(AmountNotAcceptedException.class)
    public ResponseEntity<ExceptionMessage> amountException(AmountNotAcceptedException e, HttpServletRequest request){
        ExceptionMessage message = new ExceptionMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_ACCEPTABLE.value(),
                "Amount Not Accepted",
                e.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.ok(message);
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ExceptionMessage> accountException(AccountNotFoundException e, HttpServletRequest request){

        ExceptionMessage message = new ExceptionMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Account Not Found",
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }

    @ExceptionHandler(InsufficientAmountException.class)
    public ResponseEntity<ExceptionMessage> insufficientAccountException(InsufficientAmountException e, HttpServletRequest request){

        ExceptionMessage message = new ExceptionMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Insufficient Amount cannot transfer money",
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }
}
