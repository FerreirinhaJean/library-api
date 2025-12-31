package com.example.LibraryApi.validators;

import com.example.LibraryApi.exceptions.OperationNotAllowedException;
import com.example.LibraryApi.models.Author;
import com.example.LibraryApi.repositories.BookRepository;
import org.springframework.stereotype.Component;

@Component
public class DeleteAuthorValidator implements AuthorValidator {

    private final BookRepository bookRepository;

    public DeleteAuthorValidator(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void validate(Author author) throws OperationNotAllowedException {
        if (bookRepository.existsByAuthor(author))
            throw new OperationNotAllowedException("Author has books referenced.");
    }
}
