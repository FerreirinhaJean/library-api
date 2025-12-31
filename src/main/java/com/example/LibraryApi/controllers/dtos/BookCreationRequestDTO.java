package com.example.LibraryApi.controllers.dtos;

import com.example.LibraryApi.enums.Gender;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.ISBN;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record BookCreationRequestDTO(
        @NotBlank(message = "isbn cannot is blank.")
        @ISBN(message = "isbn invalid format.")
        String isbn,

        @NotBlank(message = "title cannot is blank.")
        String title,

        @NotNull(message = "published is required.")
        @PastOrPresent
        LocalDate published,

        @NotNull(message = "gender is required")
        Gender gender,

        @NotNull(message = "price is required.")
        @Digits(integer = 18, fraction = 2, message = "price format invalid")
        @DecimalMin(value = "0.0")
        BigDecimal price,

        @NotNull(message = "idAuthor is required.")
        UUID idAuthor
) {
}
