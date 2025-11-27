package com.jhf.exception;

public class CustomException extends RuntimeException {

    private final String errorCode; // Optional: You can use this to categorize errors
    private final int statusCode;   // Optional: To store an HTTP status code for API responses

    // Constructor with message only
    public CustomException(String message) {
        super(message);
        this.errorCode = null;
        this.statusCode = 500; // Default to Internal Server Error
    }

    // Constructor with message and error code
    public CustomException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
        this.statusCode = 500;
    }

    // Constructor with message, error code, and HTTP status code
    public CustomException(String message, String errorCode, int statusCode) {
        super(message);
        this.errorCode = errorCode;
        this.statusCode = statusCode;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
