package com.blesson.jobtracker.exception;

/**
 * Thrown when a JobApplication (or other resource) isn't found by id.
 * Caught centrally by GlobalExceptionHandler and turned into a 404.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
