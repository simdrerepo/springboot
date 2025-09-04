package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.User;
import com.example.demo.services.UserService;;
@RestController
@RequestMapping("/api/user")
public class UserController {
@Autowired
private UserService userService;


public UserController(UserService userService){
    this.userService=userService;
}

public List<User> returnAllUser(){
    return this.userService.getAll();
}

public User returnOneUser(String id){
    return null;
}
}
