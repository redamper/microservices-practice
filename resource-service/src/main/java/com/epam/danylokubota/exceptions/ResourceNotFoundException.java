package com.epam.danylokubota.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String reason) {
        super(reason);
    }
}
