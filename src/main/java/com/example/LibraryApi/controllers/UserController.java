package com.example.LibraryApi.controllers;

import com.example.LibraryApi.controllers.dtos.UserCreationRequestDTO;
import com.example.LibraryApi.controllers.mappers.UserMapper;
import com.example.LibraryApi.models.User;
import com.example.LibraryApi.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping(value = "/users")
public class UserController implements GenericController {

    private final UserMapper mapper;
    private final UserService service;

    public UserController(UserMapper mapper, UserService service) {
        this.mapper = mapper;
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody @Valid UserCreationRequestDTO userCreationRequestDTO) {
        User user = mapper.toEntity(userCreationRequestDTO);
        service.create(user);
        URI location = generateHeaderLocation(user.getId());

        return ResponseEntity.created(location).build();
    }


}
