package com.example.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.User;

import jakarta.servlet.http.HttpSession;

@RestController
public class SessionController {
    @PostMapping("/setSession")
    public String setSession(HttpSession session, User user){

        session.setAttribute("user", user);
        
        return "success";
    }
    @GetMapping("/getSession")
    public String getSession(HttpSession session){
       User user = (User) session.getAttribute("user");
        return user != null ? "success" : "error";
    }
}
