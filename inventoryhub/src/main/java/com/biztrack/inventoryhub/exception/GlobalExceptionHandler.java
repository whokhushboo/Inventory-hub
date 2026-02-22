package com.biztrack.inventoryhub.exception;

import com.biztrack.inventoryhub.Response.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException ex) {

        ErrorResponse error = new ErrorResponse(
                ex.getErrorCode(),
                ex.getMessage()
        );

        return new ResponseEntity<>(
                error,
                ex.getErrorCode().getHttpStatus()
        );
    }
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(HandlerMethodValidationException ex) {

        ErrorResponse error = new ErrorResponse(
                ErrorCode.INVALID_REQUEST ,
                ex.getReason()
        );

        return new ResponseEntity<>(
                error,
                ErrorCode.INVALID_REQUEST.getHttpStatus()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {

        ErrorResponse error = new ErrorResponse(
                ErrorCode.INVALID_REQUEST ,
                ex.getBindingResult().getAllErrors().get(0).getDefaultMessage()
        );

        return new ResponseEntity<>(
                error,
                ErrorCode.INVALID_REQUEST.getHttpStatus()
        );
    }


    // fallback handler
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {

        ErrorResponse error = new ErrorResponse(
                ErrorCode.INTERNAL_ERROR,
                "Something went wrong"
        );

        return new ResponseEntity<>(
                error,
                ErrorCode.INTERNAL_ERROR.getHttpStatus()
        );
    }
}
//.m.m.a.ExceptionHandlerExceptionResolver : Resolved [java.lang.RuntimeException: Username already exists]