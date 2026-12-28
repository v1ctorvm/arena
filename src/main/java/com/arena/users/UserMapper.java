package com.arena.users;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User map(UserRequestDTO userRequestDTO){
        User model = new User();

        model.setName(userRequestDTO.name());
        model.setEmail(userRequestDTO.email());
        model.setPassword(userRequestDTO.password());

        return model;
    }

    public UserResponseDTO map(User userModel){
        return new UserResponseDTO(userModel.getId(), userModel.getName(), userModel.getEmail());
    }
}
