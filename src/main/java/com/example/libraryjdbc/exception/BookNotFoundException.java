package com.example.libraryjdbc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * @author Anatoliy Shikin
 */
public class BookNotFoundException extends ResponseStatusException {
    public BookNotFoundException(Long id) {
        super(HttpStatus.NOT_FOUND, "Book not found with id: " + id);
    }
}
