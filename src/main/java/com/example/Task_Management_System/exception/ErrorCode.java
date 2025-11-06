package com.example.Task_Management_System.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    // Validation Errors
    VALIDATION_ERROR("VAL-001", "Validation failed");




    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

}