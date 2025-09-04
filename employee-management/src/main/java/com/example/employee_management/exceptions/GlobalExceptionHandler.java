package com.example.employee_management.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>> handleAllExceptions(Exception e){
        Map<String,String> error = new HashMap<>();
        if(e.getCause() instanceof org.hibernate.exception.ConstraintViolationException){
            error.put("error","Email already exists");
            return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
        }
        error.put("error",e.getMessage());
        return new ResponseEntity<>(error,HttpStatus.BAD_GATEWAY);
    }
}
