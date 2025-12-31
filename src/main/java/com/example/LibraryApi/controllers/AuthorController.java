package com.example.LibraryApi.controllers;

import com.example.LibraryApi.controllers.dtos.AuthorRequestDTO;
import com.example.LibraryApi.controllers.dtos.AuthorResponseDTO;
import com.example.LibraryApi.controllers.mappers.AuthorMapper;
import com.example.LibraryApi.models.Author;
import com.example.LibraryApi.services.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/authors")
@PreAuthorize("hasAnyRole('ADMIN')")
public class AuthorController implements GenericController {

    private final AuthorService service;
    private final AuthorMapper mapper;

    public AuthorController(AuthorService service, AuthorMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }


    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid AuthorRequestDTO authorRequestDTO) {
        Author author = mapper.toEntity(authorRequestDTO);
        service.save(author);
        URI location = generateHeaderLocation(author.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponseDTO> findById(@PathVariable(name = "id") UUID uuid) {
        Author author = service.findById(uuid);

        if (author == null)
            return ResponseEntity.notFound().build();

        AuthorResponseDTO responseDTO = mapper.toDto(author);
        return ResponseEntity.ok(responseDTO);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        Author author = service.findById(id);
        if (author == null)
            return ResponseEntity.notFound().build();

        service.delete(author);
        return ResponseEntity.noContent().build();
    }


    @GetMapping
    public ResponseEntity<List<AuthorResponseDTO>> list(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "nationality", required = false) String nationality
    ) {
        List<Author> authors = service.listByFilters(name, nationality);

        List<AuthorResponseDTO> response = authors
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id, @RequestBody @Valid AuthorRequestDTO authorDto) {
        Author author = service.findById(id);
        if (author == null)
            return ResponseEntity.notFound().build();

        author.setName(authorDto.name());
        author.setBirthDate(authorDto.birthDate());
        author.setNationality(authorDto.nationality());

        service.update(author);

        return ResponseEntity.noContent().build();
    }


}
