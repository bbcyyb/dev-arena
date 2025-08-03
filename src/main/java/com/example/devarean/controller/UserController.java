package com.example.devarean.controller;

import com.example.devarean.pojo.dto.UserDto;
import com.example.devarean.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")  //  localhost:8088/user/**
public class UserController {

    @Autowired
    UserService userService;

    // add
    @PostMapping
    public String add(@RequestBody UserDto user) {
        userService.add(user);
        return "success";
    }

    // query

    // update

    //delete
}
