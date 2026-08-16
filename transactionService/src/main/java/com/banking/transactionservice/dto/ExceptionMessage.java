package com.banking.transactionservice.dto;

import java.time.LocalDateTime;

public record ExceptionMessage(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
