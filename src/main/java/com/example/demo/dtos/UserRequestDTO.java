package com.example.demo.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.lang.NonNull;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserRequestDTO {
    
    private UUID id;
    @JsonProperty("username")
    @NonNull
    private String username;
    @JsonProperty("email")
    @NonNull
    private String email;
    @NonNull
    @JsonProperty("password")
    private String password;
    private LocalDateTime created; 
}
