package com.material.resources.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@ControllerAdvice
public class EntityExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(DuplicateException.class)
    ResponseEntity<ExceptionInfo> handleDuplicateException(DuplicateException ex, HttpServletRequest request) {
        ExceptionInfo exceptionInfo = ex.getExceptionInfo();
        exceptionInfo.setPublicErrorInfo(request, HttpStatus.CONFLICT);
        return new ResponseEntity<>(exceptionInfo, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(AccessDeniedException.class)
    ResponseEntity<ExceptionInfo> handleAccessDeniedException(AccessDeniedException ex, HttpServletRequest request) {
        ExceptionInfo exceptionInfo = ex.getExceptionInfo();
        exceptionInfo.setPublicErrorInfo(request, HttpStatus.FORBIDDEN);
        return new ResponseEntity<>(exceptionInfo, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    ResponseEntity<ExceptionInfo> handleEntityNotFoundException(EntityNotFoundException ex, HttpServletRequest request) {
        ExceptionInfo exceptionInfo = ex.getExceptionInfo();
        exceptionInfo.setPublicErrorInfo(request, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(exceptionInfo, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IncorrectVariableException.class)
    ResponseEntity<ExceptionInfo> handleIncorrectVariableException(IncorrectVariableException ex, HttpServletRequest request) {
        ExceptionInfo exceptionInfo = ex.getExceptionInfo();
        exceptionInfo.setPublicErrorInfo(request, HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(exceptionInfo, HttpStatus.BAD_REQUEST);
    }
}
