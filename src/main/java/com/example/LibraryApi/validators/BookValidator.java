package com.example.LibraryApi.validators;

import com.example.LibraryApi.exceptions.DuplicatedRecordException;
import com.example.LibraryApi.models.Book;
import com.example.LibraryApi.repositories.BookRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BookValidator {

    private final BookRepository repository;

    public BookValidator(BookRepository repository) {
        this.repository = repository;
    }

    public void validate(Book book) {
        if (existsIsbn(book))
            throw new DuplicatedRecordException("ISBN already exists.");
    }

    private boolean existsIsbn(Book book) {
        Optional<Book> bookOptional = repository.findByIsbn(book.getIsbn());

        if (bookOptional.isPresent()) {
            if (book.getId() == null)
                return true;

            Book bookRepo = bookOptional.get();
            return !book.getId().equals(bookRepo.getId());
        }

        return false;
    }

}
