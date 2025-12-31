package com.example.LibraryApi.services;

import com.example.LibraryApi.enums.Gender;
import com.example.LibraryApi.exceptions.OperationNotAllowedException;
import com.example.LibraryApi.models.Book;
import com.example.LibraryApi.repositories.BookRepository;
import com.example.LibraryApi.repositories.specs.BookSpecification;
import com.example.LibraryApi.validators.BookValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BookService {

    private final BookRepository repository;
    private final BookValidator validator;

    public BookService(BookRepository repository, BookValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public Book save(Book book) {
        validator.validate(book);
        return repository.save(book);
    }

    public Book getById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Book book) {
        repository.delete(book);
    }

    public Page<Book> search(
            String isbn,
            String title,
            Gender gender,
            Integer yearPublished,
            String author,
            Integer page,
            Integer limit,
            String sort
    ) {
        Specification<Book> specs = (root, query, cb) -> cb.conjunction();

        if (isbn != null)
            specs = specs.and(BookSpecification.isbnIsEqual(isbn));
        if (title != null)
            specs = specs.and(BookSpecification.titleLike(title));
        if (gender != null)
            specs = specs.and(BookSpecification.genderIsEqual(gender));
        if (yearPublished != null)
            specs = specs.and(BookSpecification.yearPublishedIsEqual(yearPublished));
        if (author != null)
            specs = specs.and(BookSpecification.nameAuthorLike(author));


        Direction direction = sort.equals("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageRequest = PageRequest.of(page, limit, Sort.by(direction, "title"));
        return repository.findAll(specs, pageRequest);
    }

    public Book update(Book book) {
        validator.validate(book);

        if (book.getId() == null)
            throw new OperationNotAllowedException("Id of book must required to update.");

        return repository.save(book);
    }
}
