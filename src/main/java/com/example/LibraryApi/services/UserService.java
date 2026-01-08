package com.example.LibraryApi.services;

import com.example.LibraryApi.models.User;
import com.example.LibraryApi.repositories.UserRepository;
import com.example.LibraryApi.validators.UserValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final UserValidator validator;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder, UserValidator validator) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.validator = validator;
    }


    public User create(User user) {
        validator.validate(user);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    public User findByEmail(String email) {
        return repository.findByEmail(email);
    }
}
