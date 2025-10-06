package com.material.resources.exception;

public class EntityNotFoundException extends RuntimeException {
    Class aClass;
    public EntityNotFoundException(String message, Class aClass) {
        super(message);
        this.aClass = aClass;
    }

    public ExceptionInfo getExceptionInfo () {
        return new ExceptionInfo(
                getMessage(),
                this.aClass
        );

    }
}
