package com.backend.exception;

public class MissingFieldException extends RuntimeException {
    private final String fieldName;

    public MissingFieldException(String fieldName) {
        super(String.format("%s is required", fieldName));
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}
