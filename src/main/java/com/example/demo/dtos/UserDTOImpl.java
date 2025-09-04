package com.example.demo.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import com.mongodb.lang.NonNull;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Builder

public class UserDTOImpl implements UserDTO {
    
    @NonNull
    private UUID id;
    @NonNull
    private String username;
    @NonNull
    private String email;
    @NonNull
    private String password;
    @NonNull
    private LocalDateTime created;

}
