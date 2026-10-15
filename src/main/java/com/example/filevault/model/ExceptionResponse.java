package com.example.filevault.model;

import java.time.LocalDateTime;

public record ExceptionResponse(
        String code,
        String message,
        Integer status,
        LocalDateTime timestamp
) {
    public static ExceptionResponse of(String code, String message, Integer status) {
        return new ExceptionResponse(code, message, status, LocalDateTime.now());
    }
}
