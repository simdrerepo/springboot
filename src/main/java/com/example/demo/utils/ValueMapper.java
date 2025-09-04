package com.example.demo.utils;

import com.example.demo.dtos.UserRequestDTO;
import com.example.demo.dtos.UserResponseDTO;
import com.example.demo.models.User;

public class ValueMapper {
    



    public static UserResponseDTO convertToResponseDTO(User user){
        UserResponseDTO response = new UserResponseDTO();
        response.setCreated(user.getCreated());
        response.setEmail(user.getEmail());
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        return response;
    }

    public static User createAndConvertToUser(UserRequestDTO request){

	//warum funzt du nicht??

        return null;
    }
}
