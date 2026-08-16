package com.banking.cardservice.handler;

import com.banking.cardservice.dto.ExceptionMessage;
import com.banking.cardservice.exceptions.AccountNotFoundException;
import com.banking.cardservice.exceptions.CardNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ExceptionHandlingClass {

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
    @ExceptionHandler(CardNotFoundException.class)
    public ResponseEntity<ExceptionMessage> cardException(CardNotFoundException e, HttpServletRequest request){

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

}
