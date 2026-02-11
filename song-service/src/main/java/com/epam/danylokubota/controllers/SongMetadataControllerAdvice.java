package com.epam.danylokubota.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.epam.danylokubota.exceptions.SongAlreadyExistsException;
import com.epam.danylokubota.exceptions.SongNotFoundException;

@RestControllerAdvice
public class SongMetadataControllerAdvice {

    private static final List<String> VALIDATORS_PRIORITY = List.of("Pattern", "Size", "NotBlank");

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException exception) {
        var collected = exception.getBindingResult().getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        Function.identity(),
                        (fe1, fe2) -> {
                            var priority = VALIDATORS_PRIORITY;
                            int p1 = priority.indexOf(fe1.getCode());
                            int p2 = priority.indexOf(fe2.getCode());
                            if (p1 == -1)
                                p1 = Integer.MAX_VALUE;
                            if (p2 == -1)
                                p2 = Integer.MAX_VALUE;
                            return p1 <= p2 ? fe1 : fe2;
                        }));

        var details = collected.entrySet()
                .stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().getDefaultMessage()));
        var body = new HashMap<String, Object>();
        body.put("errorMessage", "Validation error");
        body.put("errorCode", "400");
        body.put("details", details);
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleMalformedJson(HttpMessageNotReadableException exception) {
        var body = new HashMap<String, Object>();
        var cause = exception.getMostSpecificCause();
        body.put("errorMessage",
                "Malformed request body: " + (cause != null ? cause.getMessage() : exception.getMessage()));
        body.put("errorCode", "400");
        return ResponseEntity.badRequest().body(body);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(SongNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleMissingResourceException(
            SongNotFoundException exception) {
        var body = new HashMap<String, Object>();
        body.put("errorMessage", exception.getMessage());
        body.put("errorCode", "404");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(SongAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleConflictResourceException(
            SongAlreadyExistsException exception) {
        var body = new HashMap<String, Object>();
        body.put("errorMessage", exception.getMessage());
        body.put("errorCode", "409");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleWrongArgumentResourceException(
            MethodArgumentTypeMismatchException exception) {
        var body = new HashMap<String, Object>();
        body.put("errorMessage", exception.getMessage());
        body.put("errorCode", "400");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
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

}
