package com.example.LibraryApi.controllers.dtos;

import org.springframework.http.HttpStatus;

import java.util.List;

public record ErrorResponseDTO(
        int statusCode,
        String message,
        List<FieldErrorDTO> errors
) {

    public static ErrorResponseDTO badRequest(String message) {
        return new ErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), message, List.of());
    }

    public static ErrorResponseDTO conflict(String message) {
        return new ErrorResponseDTO(HttpStatus.CONFLICT.value(), message, List.of());
    }


}
