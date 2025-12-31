package com.example.LibraryApi.controllers;

import com.example.LibraryApi.controllers.dtos.BookCreationRequestDTO;
import com.example.LibraryApi.controllers.dtos.BookDetailsResponseDTO;
import com.example.LibraryApi.controllers.mappers.BookMapper;
import com.example.LibraryApi.enums.Gender;
import com.example.LibraryApi.models.Book;
import com.example.LibraryApi.services.AuthorService;
import com.example.LibraryApi.services.BookService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
public class BookController implements GenericController {

    private final BookService service;
    private final BookMapper mapper;
    private final AuthorService authorService;

    public BookController(BookService service, BookMapper mapper, AuthorService authorService) {
        this.service = service;
        this.mapper = mapper;
        this.authorService = authorService;
    }


    @PostMapping
    public ResponseEntity<?> save(@RequestBody @Valid BookCreationRequestDTO bookCreationRequestDTO) {
        Book book = service.save(mapper.toEntity(bookCreationRequestDTO));
        URI location = generateHeaderLocation(book.getId());
        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDetailsResponseDTO> findById(@PathVariable("id") UUID id) {
        Book book = service.getById(id);

        if (book == null)
            return ResponseEntity.notFound().build();

        BookDetailsResponseDTO responseDTO = mapper.toDto(book);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        Book book = service.getById(id);
        if (book == null)
            return ResponseEntity.notFound().build();

        service.delete(book);
        return ResponseEntity.noContent().build();
    }


    @GetMapping
    public ResponseEntity<Page<BookDetailsResponseDTO>> list(
            @RequestParam(value = "isbn", required = false) String isbn,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "gender", required = false) Gender gender,
            @RequestParam(value = "year_published", required = false) Integer yearPublished,
            @RequestParam(value = "author", required = false) String author,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "limit", defaultValue = "10") Integer limit,
            @RequestParam(value = "sort", defaultValue = "asc") String sort
    ) {
        Page<Book> books = service.search(isbn, title, gender, yearPublished, author, page, limit, sort);
        Page<BookDetailsResponseDTO> pageResponse = books.map(mapper::toDto);

        return ResponseEntity.ok(pageResponse);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable UUID id,
            @RequestBody @Valid BookCreationRequestDTO bookCreationRequestDTO
    ) {
        Book book = service.getById(id);
        if (book == null)
            return ResponseEntity.notFound().build();

        book.setIsbn(bookCreationRequestDTO.isbn());
        book.setTitle(bookCreationRequestDTO.title());
        book.setPrice(bookCreationRequestDTO.price());
        book.setGender(bookCreationRequestDTO.gender());
        book.setPublished(bookCreationRequestDTO.published());
        book.setAuthor(authorService.findById(bookCreationRequestDTO.idAuthor()));

        service.update(book);

        return ResponseEntity.noContent().build();
    }


}
