package com.practice.MiniExceptionHandler.exception.custom;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND,reason = "user does not exist")
public class LoginException extends RuntimeException{
    public LoginException(String msg){
        super(msg);
        System.out.println(msg + "exception handled");
    }
}
