package com.pdf.annotation.system.pdf.annotation.system.exception;

public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L; // recommended for Serializable classes

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
