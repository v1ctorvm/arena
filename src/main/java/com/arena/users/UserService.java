package com.arena.users;

import com.arena.exceptions.EmailAlreadyExistsException;
import com.arena.exceptions.UserNotFoundException;
import com.arena.users.dto.UserResponseDTO;
import com.arena.users.dto.UserUpdateRequestDTO;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper mapper;


    public UserService(UserRepository repository,
                       PasswordEncoder passwordEncoder,
                       UserMapper mapper) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
    }


    public User createUser(User user){

        Optional<User> userModelOptional = repository.findByEmail(user.getEmail());

        if (userModelOptional.isPresent()){
            throw new EmailAlreadyExistsException("Email already in use");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public List<UserResponseDTO> findAllUsers(){

        List<User> users = repository.findAll();

        return users.stream()
                .map(mapper::map)
                .collect(Collectors.toList());
    }

    public UserResponseDTO findUserById(Long id){
        return mapper.map(findUserByIdOrThrow(id));
    }

    public UserResponseDTO updateUser(Long id, UserUpdateRequestDTO updateRequestDTO){
        User model = findUserByIdOrThrow(id);

        model.setEmail(updateRequestDTO.email());
        model.setName(updateRequestDTO.name());

        repository.save(model);

        return mapper.map(model);
    }

    public void deleteUser(Long id) {
        User model = findUserByIdOrThrow(id);

        repository.delete(model);
    }

    private User findUserByIdOrThrow(Long id){
        return repository.findById(id).orElseThrow(() -> new
                UserNotFoundException("User with id " + id + " not found"));
    }

}
