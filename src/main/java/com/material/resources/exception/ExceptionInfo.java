package com.material.resources.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.Date;

@Data
public class ExceptionInfo {
    private String message;
    private Date timestamp;
    private int status;
    private String error;
    private String path;
    private Class aClass;


    public ExceptionInfo(String message) {
        this.message = message;
    }
    public ExceptionInfo(String message, Class aClass) {
        this.message = message;
        this.aClass = aClass;
    }

    public void setPublicErrorInfo(HttpServletRequest request, HttpStatus status){
        this.timestamp = new Date();
        this.error = this.message;
        this.status = status.value();
        this.path = request.getRequestURI();
    }

    public void setPublicErrorInfo(HttpServletRequest request, HttpStatus status, Class aClass){
        this.timestamp = new Date();
        this.error = this.message;
        this.status = status.value();
        this.path = request.getRequestURI();
        this.aClass = aClass;
    }
}
