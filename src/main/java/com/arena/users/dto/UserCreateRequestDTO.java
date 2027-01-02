package com.arena.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserCreateRequestDTO(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String password
) {}
