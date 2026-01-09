package org.example.Utils;

import org.example.DTO.UserResponseDTO;
import org.example.Users;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponseDTO toUserResponseDTO(Users user){
        return UserResponseDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .age(user.getAge())
                .name(user.getName())
                .role(user.getRoles())
                .build();
    }
}
