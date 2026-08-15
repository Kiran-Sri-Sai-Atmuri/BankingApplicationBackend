package com.ecommerce.accountservice.dto;

import java.time.LocalDateTime;

public record ExceptionMessage(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path

) {
}
