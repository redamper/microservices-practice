package com.epam.danylokubota.exceptions;

public class AwsResourceException extends RuntimeException {
    public AwsResourceException(String message) {
        super(message);
    }
}
