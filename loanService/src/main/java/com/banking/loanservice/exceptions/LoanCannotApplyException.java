package com.banking.loanservice.exceptions;

public class LoanCannotApplyException extends RuntimeException {
    public LoanCannotApplyException(String message) {
        super(message);
    }
}
