package com.example.LibraryApi.repositories.specs;

import com.example.LibraryApi.enums.Gender;
import com.example.LibraryApi.models.Book;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class BookSpecification {

    public static Specification<Book> isbnIsEqual(String isbn) {
        return (root, query, cb) -> cb.equal(root.get("isbn"), isbn);
    }

    public static Specification<Book> titleLike(String title) {
        return (root, query, cb) -> cb.like(cb.upper(root.get("title")), String.format("%%%s%%", title.toUpperCase()));
    }

    public static Specification<Book> genderIsEqual(Gender gender) {
        return (root, query, cb) -> cb.equal(root.get("gender"), gender);
    }

    public static Specification<Book> yearPublishedIsEqual(Integer yearPublished) {
        return (root, query, cb) -> cb.equal(
                cb.function("to_char", String.class, root.get("published"), cb.literal("YYYY")),
                yearPublished.toString()
        );
    }

    public static Specification<Book> nameAuthorLike(String name) {
        return (root, query, cb) -> {
            Join<Object, Object> authorJoin = root.join("author", JoinType.LEFT);
            return cb.like(cb.upper(authorJoin.get("name")), String.format("%%%s%%", name));
        };
    }

}
