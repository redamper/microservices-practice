package com.epam.danylokubota.exceptions;

public class Mp3ParseException extends RuntimeException {

    public Mp3ParseException(Exception cause) {
        super(cause);
    }

    public Mp3ParseException(String message) {
        super(message);
    }
}
