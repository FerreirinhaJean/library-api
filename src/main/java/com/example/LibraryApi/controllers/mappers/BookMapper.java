package com.example.LibraryApi.controllers.mappers;

import com.example.LibraryApi.controllers.dtos.BookCreationRequestDTO;
import com.example.LibraryApi.controllers.dtos.BookDetailsResponseDTO;
import com.example.LibraryApi.models.Book;
import com.example.LibraryApi.repositories.AuthorRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring", uses = AuthorMapper.class)
public abstract class BookMapper {

    @Autowired
    AuthorRepository authorRepository;

    @Mapping(source = "idAuthor", target = "author")
    public abstract Book toEntity(BookCreationRequestDTO bookCreationRequestDTO);

    public abstract BookDetailsResponseDTO toDto(Book book);

}
