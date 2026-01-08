package com.example.LibraryApi.controllers.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record UserCreationRequestDTO(
        @NotBlank(message = "username is required.")
        String username,

        @NotBlank(message = "password is required.")
        @Size(min = 6, max = 8, message = "Invalid length, size to password must min 6 and max 8 characters.")
        String password,

        @Email(message = "Invalid email")
        String email,

        List<String> roles
) {
}
