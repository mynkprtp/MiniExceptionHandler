package com.practice.MiniExceptionHandler.controller;

import com.practice.MiniExceptionHandler.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class UserController {

    @GetMapping("/login/{id}")
    public ResponseEntity<User> loginUser(@PathVariable("id") String id){
        User user = new User("1","mayank","mayank@gmail.com");
        if(id.equals("1"))
            return new ResponseEntity<> (user,HttpStatus.OK);
        throw new ClassCastException("Heyyy, you dont belong here.");
    }
}
