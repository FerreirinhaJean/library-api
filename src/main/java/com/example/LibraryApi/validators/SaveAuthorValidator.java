package com.example.LibraryApi.validators;

import com.example.LibraryApi.exceptions.DuplicatedRecordException;
import com.example.LibraryApi.models.Author;
import com.example.LibraryApi.repositories.AuthorRepository;
import org.springframework.stereotype.Component;

@Component
public class SaveAuthorValidator implements AuthorValidator {
    private final AuthorRepository repository;

    public SaveAuthorValidator(AuthorRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validate(Author author) throws DuplicatedRecordException {
        if (existsAuthor(author))
            throw new DuplicatedRecordException("Author already exists.");
    }

    private boolean existsAuthor(Author author) {
        Author authorRepo = repository.findByNameAndBirthDateAndNationality(
                        author.getName(),
                        author.getBirthDate(),
                        author.getNationality())
                .orElse(null);

        if (author.getId() == null)
            return authorRepo != null;

        return authorRepo != null && !author.getId().equals(authorRepo.getId());
    }
}
