package com.example.LibraryApi.services;

import com.example.LibraryApi.exceptions.DuplicatedRecordException;
import com.example.LibraryApi.exceptions.OperationNotAllowedException;
import com.example.LibraryApi.models.Author;
import com.example.LibraryApi.repositories.AuthorRepository;
import com.example.LibraryApi.validators.AuthorValidator;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorValidator saveValidator;
    private final AuthorValidator deleteValidator;


    public AuthorService(
            AuthorRepository authorRepository,
            @Qualifier("saveAuthorValidator") AuthorValidator saveValidator,
            @Qualifier("deleteAuthorValidator") AuthorValidator deleteValidator) {
        this.authorRepository = authorRepository;
        this.saveValidator = saveValidator;
        this.deleteValidator = deleteValidator;
    }

    public Author save(Author author) throws DuplicatedRecordException {
        saveValidator.validate(author);
        return authorRepository.save(author);
    }

    public Author findById(UUID uuid) {
        return authorRepository.findById(uuid).orElse(null);
    }


    public void delete(Author author) throws OperationNotAllowedException {
        deleteValidator.validate(author);
        authorRepository.deleteById(author.getId());
    }

    public List<Author> listByFilters(String name, String nationality) {
        Author author = new Author();
        author.setName(name);
        author.setNationality(nationality);

        ExampleMatcher matcher = ExampleMatcher
                .matching()
                .withIgnoreNullValues()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        Example<Author> example = Example.of(author, matcher);

        return authorRepository.findAll(example);
    }

    public Author update(Author author) throws OperationNotAllowedException {
        if (author.getId() == null)
            throw new OperationNotAllowedException("Id of author must required to update.");

        saveValidator.validate(author);
        return authorRepository.save(author);
    }
}
