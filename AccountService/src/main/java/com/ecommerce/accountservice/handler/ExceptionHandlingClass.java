package com.ecommerce.accountservice.handler;

import com.ecommerce.accountservice.dto.ExceptionMessage;
import com.ecommerce.accountservice.exceptions.AccountNotFoundException;
import com.ecommerce.accountservice.exceptions.BusinessException;
import com.ecommerce.accountservice.exceptions.CustomerNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ExceptionHandlingClass {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ExceptionMessage> customerException(CustomerNotFoundException e, HttpServletRequest request){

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
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ExceptionMessage> businessException(BusinessException e, HttpServletRequest request){

        ExceptionMessage message = new ExceptionMessage(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Account Must have one PRIMARY Customer",
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }

}
