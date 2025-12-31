package com.example.LibraryApi.controllers.dtos;

import com.example.LibraryApi.enums.Gender;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record BookDetailsResponseDTO(
        UUID id,
        String isbn,
        String title,
        LocalDate published,
        Gender gender,
        BigDecimal price,
        AuthorResponseDTO author
) {
}
