package com.oms.createorderapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InventoryNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleInventoryException(InventoryNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("status", "FAILED");
        error.put("message", ex.getMessage());

        // Returns HTTP 400 instead of 500
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}