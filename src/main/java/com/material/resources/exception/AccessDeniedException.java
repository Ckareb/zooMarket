package com.material.resources.exception;

public class AccessDeniedException extends RuntimeException {
    private static final String DEFAULT_MESSAGE= "Авторизуйтесь перед получением доступа" ;

    public AccessDeniedException() {
        super(DEFAULT_MESSAGE);
    }

    public AccessDeniedException(String message) {
        super(message);
    }

    public ExceptionInfo getExceptionInfo () {
        return new ExceptionInfo(getMessage());
    }
}
