package com.example.LibraryApi.controllers.dtos;

import com.example.LibraryApi.models.Author;

import java.time.LocalDate;
import java.util.UUID;

public record AuthorResponseDTO(
        UUID id,
        String name,
        LocalDate birthDate,
        String nationality
) {

}
