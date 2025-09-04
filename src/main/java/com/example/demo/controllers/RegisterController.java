package com.example.demo.controllers;

import java.time.LocalDateTime;
import java.util.UUID;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.APIResponse;
import com.example.demo.dtos.UserRequestDTO;
import com.example.demo.dtos.UserResponseDTO;
import com.example.demo.services.UserService;

@RestController
public class RegisterController {
    @Autowired
    private UserService userService;
    @Value("${saltrounds}")
    Integer saltrounds;
    private final String success = "success";
    private final String error = "error";

    @PostMapping(value = "/register", consumes = "application/json")
    public ResponseEntity<APIResponse<UserResponseDTO>> register(@RequestBody UserRequestDTO user) {
        try {
            if (false == this.userService.existsByEmail(user.getEmail())
                    | false == this.userService.existsByUsername(user.getUsername())) {

                this.userService.saveUser(user);
                APIResponse<UserResponseDTO> apiResponse = APIResponse.<UserResponseDTO>builder().status(this.success)
                        .build();
                return new ResponseEntity<>(apiResponse, HttpStatus.OK);
            }
        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

}
