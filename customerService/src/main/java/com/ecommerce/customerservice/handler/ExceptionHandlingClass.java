package com.ecommerce.customerservice.handler;

import com.ecommerce.customerservice.dto.ExceptionMessage;
import com.ecommerce.customerservice.exceptions.CustomerNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ExceptionHandlingClass {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ExceptionMessage> errorHandle(CustomerNotFoundException e, HttpServletRequest request){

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
}
