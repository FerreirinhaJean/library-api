package com.example.LibraryApi.controllers.mappers;

import com.example.LibraryApi.controllers.dtos.AuthorRequestDTO;
import com.example.LibraryApi.controllers.dtos.AuthorResponseDTO;
import com.example.LibraryApi.models.Author;
import com.example.LibraryApi.repositories.AuthorRepository;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Mapper(componentModel = "spring")
@Component
public abstract class AuthorMapper {

    public abstract Author toEntity(AuthorRequestDTO authorRequestDTO);

    public abstract AuthorResponseDTO toDto(Author author);

    @Autowired
    AuthorRepository repository;

    public Author fromId(UUID authorId) {
        return repository.findById(authorId).orElse(null);
    }


}
