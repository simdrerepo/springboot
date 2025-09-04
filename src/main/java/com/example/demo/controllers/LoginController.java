package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.UserDTO;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpSession;
@RestController
public class LoginController {

    @Value("${saltrounds}")
    int saltrounds;
    @Autowired
   private UserService userService;
    
  

   @PostMapping("/login")
    public String login(@RequestBody UserDTO user,HttpSession session){
       
  /*       BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(saltrounds);
        String pw = encoder.encode(user.getPassword());

        if(encoder.matches(user.getPassword(),pw)){
            session.setAttribute("user", userDTO);
            return "success";
        }
        else */
        return "failure";
    }

}
