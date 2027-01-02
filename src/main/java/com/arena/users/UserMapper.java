package com.arena.users;

import com.arena.users.dto.UserCreateRequestDTO;
import com.arena.users.dto.UserResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User map(UserCreateRequestDTO userCreateRequestDTO){
        User model = new User();

        model.setName(userCreateRequestDTO.name());
        model.setEmail(userCreateRequestDTO.email());
        model.setPassword(userCreateRequestDTO.password());

        return model;
    }

    public UserResponseDTO map(User userModel){
        return new UserResponseDTO(userModel.getId(), userModel.getName(), userModel.getEmail());
    }
}
