package com.mrunali.specification;

import org.springframework.data.jpa.domain.Specification;

import com.mrunali.models.Book;

public class BookSpecification {

	public static Specification<Book> hasBookName(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isEmpty()) return null;
            return cb.like(cb.lower(root.get("bookName")), "%" + name.toLowerCase() + "%");
        };
    }

    public static Specification<Book> hasAuthorName(String authorName) {
        return (root, query, cb) -> {
            if (authorName == null || authorName.isEmpty()) return null;
            return cb.like(cb.lower(root.join("authors").get("authorName")), "%" + authorName.toLowerCase() + "%");
        };
    }
}
