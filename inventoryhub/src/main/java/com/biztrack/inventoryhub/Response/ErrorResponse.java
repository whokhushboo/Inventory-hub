package com.biztrack.inventoryhub.Response;

import com.biztrack.inventoryhub.exception.ErrorCode;

import java.time.LocalDateTime;

public class ErrorResponse {

    private final String errorCode;
    private final String message;
    private final LocalDateTime timestamp;

    public ErrorResponse(ErrorCode errorCode, String message) {
        this.errorCode = errorCode.name();
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
