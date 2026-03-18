package com.oms.createorderapi.exception;

// Custom exception for business logic
public class InventoryNotFoundException extends RuntimeException {
    public InventoryNotFoundException(String message) {
        super(message);
    }
}