package com.epam.danylokubota.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.epam.danylokubota.exceptions.AwsResourceException;
import com.epam.danylokubota.exceptions.Mp3ParseException;
import com.epam.danylokubota.exceptions.ResourceNotFoundException;

@RestControllerAdvice
public class ResourceControllerAdvice {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(Mp3ParseException.class)
    public ResponseEntity<Map<String, String>> handleParseExceptions(Mp3ParseException exception) {
        var body = new HashMap<String, String>();
        body.put("errorMessage", exception.getMessage());
        body.put("errorCode", "400");
        return ResponseEntity.badRequest()
                .body(body);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentExceptions(
            IllegalArgumentException exception) {
        var body = new HashMap<String, String>();
        body.put("errorMessage", exception.getMessage());
        body.put("errorCode", "400");
        return ResponseEntity.badRequest()
                .body(body);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleMissingResourceException(
            ResourceNotFoundException exception) {
        var body = new HashMap<String, String>();
        body.put("errorMessage", exception.getMessage());
        body.put("errorCode", "404");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(AwsResourceException.class)
    public ResponseEntity<Map<String, String>> handleAwsException(
            AwsResourceException exception) {
        var body = new HashMap<String, String>();
        body.put("errorMessage", exception.getMessage());
        body.put("errorCode", "500");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
