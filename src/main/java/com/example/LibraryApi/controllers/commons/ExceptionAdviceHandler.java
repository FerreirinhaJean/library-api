package com.example.LibraryApi.controllers.commons;

import com.example.LibraryApi.controllers.dtos.ErrorResponseDTO;
import com.example.LibraryApi.controllers.dtos.FieldErrorDTO;
import com.example.LibraryApi.exceptions.DuplicatedRecordException;
import com.example.LibraryApi.exceptions.OperationNotAllowedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ExceptionAdviceHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErrorResponseDTO handlerMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        List<FieldError> fieldErrors = exception.getFieldErrors();

        List<FieldErrorDTO> errorList = fieldErrors
                .stream()
                .map(
                        fieldError -> new FieldErrorDTO(fieldError.getField(), fieldError.getDefaultMessage())
                )
                .collect(Collectors.toList());

        return new ErrorResponseDTO(
                HttpStatus.UNPROCESSABLE_ENTITY.value(),
                "Validation error.",
                errorList
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handlerHttpMessageNotReadableException(HttpMessageNotReadableException exception) {
        return new ErrorResponseDTO(
                HttpStatus.BAD_REQUEST.value(),
                "The request body could not be read. Please check the format of the data you provided.",
                List.of()
        );
    }

    @ExceptionHandler(DuplicatedRecordException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponseDTO handlerDuplicatedRecordExecption(DuplicatedRecordException exception) {
        return ErrorResponseDTO.conflict(exception.getMessage());
    }

    @ExceptionHandler(OperationNotAllowedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handlerOperationNotAllowedException(OperationNotAllowedException exception) {
        return ErrorResponseDTO.badRequest(exception.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponseDTO handlerAccessDeniedException(AccessDeniedException exception) {
        return new ErrorResponseDTO(HttpStatus.FORBIDDEN.value(), "Access denied", List.of());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponseDTO handlerException(Exception exception) {
        return new ErrorResponseDTO(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal server error.",
                List.of()
        );
    }


}
