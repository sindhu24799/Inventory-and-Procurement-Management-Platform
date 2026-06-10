package com.enterprise.ipms.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    INTERNAL_SERVER_ERROR("IPMS-5000", "An unexpected error occurred"),
    VALIDATION_FAILED("IPMS-4000", "Validation failed"),
    RESOURCE_NOT_FOUND("IPMS-4040", "Resource not found"),
    UNAUTHORIZED("IPMS-4010", "Unauthorized access"),
    FORBIDDEN("IPMS-4030", "Access forbidden"),
    BUSINESS_RULE_VIOLATION("IPMS-4090", "Business rule violation"),
    EMAIL_ALREADY_EXISTS("IPMS-4091", "Email is already registered"),
    INVALID_CREDENTIALS("IPMS-4011", "Invalid credentials"),
    TOKEN_EXPIRED("IPMS-4012", "Token has expired"),
    TOKEN_INVALID("IPMS-4013", "Invalid token");

    private final String code;
    private final String defaultMessage;
}
