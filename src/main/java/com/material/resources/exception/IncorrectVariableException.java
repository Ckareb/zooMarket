package com.material.resources.exception;

public class IncorrectVariableException extends RuntimeException {
    public IncorrectVariableException(String message) {
        super(message);
    }
    public ExceptionInfo getExceptionInfo () {
        return new ExceptionInfo(getMessage());
    }
}
