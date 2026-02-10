package com.inventorymanagementsystemGlobalExceptionHandler;


public class InvalidInventoryException extends RuntimeException {

    public InvalidInventoryException(String message) {
        super(message);
    }
}

