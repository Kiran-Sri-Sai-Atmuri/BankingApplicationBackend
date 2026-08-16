package com.banking.transactionservice.exceptions;

public class AmountNotAcceptedException extends RuntimeException {
    public AmountNotAcceptedException(String message) {
        super(message);
    }
}
