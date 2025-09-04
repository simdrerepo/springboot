package com.example.demo.dtos;

import java.time.LocalDateTime;
import java.util.UUID;


public interface UserDTO {

    
    public String getEmail();
    public String getUsername();
    public String getPassword();
    public UUID getId();
    public LocalDateTime getCreated(); 
}