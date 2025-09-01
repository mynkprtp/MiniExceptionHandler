package com.practice.MiniExceptionHandler.exception;

import com.practice.MiniExceptionHandler.exception.custom.LoginException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyExceptionHandler {
    @ExceptionHandler(LoginException.class)
    public ResponseEntity<String> handleLoginException(LoginException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ClassCastException.class)
    public ResponseEntity<String> classCastExceptionHandler(ClassCastException ex) {
        return new ResponseEntity<>("ClassCastException occured"+ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
