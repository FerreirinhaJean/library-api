package com.example.LibraryApi.controllers.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record AuthorRequestDTO(
        @Size(max = 100, message = "name must not exceed 100 characteres.")
        @NotBlank(message = "name is required.")
        String name,

        @PastOrPresent(message = "the date must be either today or in the past.")
        @NotNull(message = "birthDate is required.")
        LocalDate birthDate,

        @Size(max = 80, message = "nationality must not exceed 80 characteres.")
        @NotBlank(message = "nationality is required.")
        String nationality
) {
}
