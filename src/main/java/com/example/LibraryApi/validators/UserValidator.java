package com.example.LibraryApi.validators;

import com.example.LibraryApi.exceptions.DuplicatedRecordException;
import com.example.LibraryApi.models.User;
import com.example.LibraryApi.repositories.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserValidator {

    private final UserRepository repository;

    public UserValidator(UserRepository repository) {
        this.repository = repository;
    }

    public void validate(User user) {
        if (repository.existsByUsername(user.getUsername()))
            throw new DuplicatedRecordException("Username already exists.");
    }


}
