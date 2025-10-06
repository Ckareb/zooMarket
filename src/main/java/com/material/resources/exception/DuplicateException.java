package com.material.resources.exception;

public class DuplicateException extends RuntimeException {
    public DuplicateException(String message) {
        super(message);
    }

    public ExceptionInfo getExceptionInfo () {
        return new ExceptionInfo(getMessage());
    }
}
