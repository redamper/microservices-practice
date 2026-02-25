package com.epam.danylokubota.controllers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import com.epam.danylokubota.exceptions.AwsResourceException;
import com.epam.danylokubota.exceptions.Mp3ParseException;
import com.epam.danylokubota.exceptions.ResourceNotFoundException;

import org.junit.jupiter.api.Test;

class ResourceControllerAdviceTest {

    private final ResourceControllerAdvice advice = new ResourceControllerAdvice();

    @Test
    void handleParseExceptions_returnsBadRequestBody() {
        var ex = new Mp3ParseException("bad mp3");
        var resp = advice.handleParseExceptions(ex);
        Map<String, String> body = resp.getBody();
        assertEquals("bad mp3", body.get("errorMessage"));
        assertEquals("400", body.get("errorCode"));
    }

    @Test
    void handleIllegalArgumentExceptions_returnsBadRequest() {
        var ex = new IllegalArgumentException("bad arg");
        var resp = advice.handleIllegalArgumentExceptions(ex);
        var body = resp.getBody();
        assertEquals("bad arg", body.get("errorMessage"));
        assertEquals("400", body.get("errorCode"));
    }

    @Test
    void handleMissingResourceException_returnsNotFound() {
        var ex = new ResourceNotFoundException("missing");
        var resp = advice.handleMissingResourceException(ex);
        var body = resp.getBody();
        assertEquals("missing", body.get("errorMessage"));
        assertEquals("404", body.get("errorCode"));
    }

    @Test
    void handleAwsException_returnsServerError() {
        var ex = new AwsResourceException("aws err");
        var resp = advice.handleAwsException(ex);
        var body = resp.getBody();
        assertEquals("aws err", body.get("errorMessage"));
        assertEquals("500", body.get("errorCode"));
    }
}
