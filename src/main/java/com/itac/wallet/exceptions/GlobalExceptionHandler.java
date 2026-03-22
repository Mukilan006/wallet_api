package com.itac.wallet.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.itac.wallet.response.ApiResponse;
import com.itac.wallet.utility.ResponseUtility;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleBadRequest(IllegalArgumentException ex) {
        return ResponseUtility.error(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(ResourceNotFoundException ex) {
        return ResponseUtility.error(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    // ✅ Correct 404 handler
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handle404(NoHandlerFoundException ex) {
        return ResponseUtility.error("Endpoint not found", HttpStatus.NOT_FOUND);
    }

    // ✅ fallback (real server errors)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneral(Exception ex) {
        ex.printStackTrace(); // keep for debugging
        return ResponseUtility.error("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidation(MethodArgumentNotValidException ex) {

        StringBuilder errors = new StringBuilder();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.append(error.getField())
                .append(": ")
                .append(error.getDefaultMessage())
                .append(", ");
        }

        return ResponseUtility.error(errors.toString(), HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidFormat(HttpMessageNotReadableException ex) {

        Throwable cause = ex.getCause();

        if (cause instanceof InvalidFormatException formatException) {

            String fieldName = formatException.getPath().get(0).getFieldName();

            return ResponseUtility.error(
                fieldName + " has invalid value. Allowed values: DEPOSIT, WITHDRAW",
                HttpStatus.BAD_REQUEST
            );
        }

        return ResponseUtility.error("Invalid request body", HttpStatus.BAD_REQUEST);
    }
}