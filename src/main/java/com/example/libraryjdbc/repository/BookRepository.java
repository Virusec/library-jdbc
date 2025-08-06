package com.example.libraryjdbc.repository;

import com.example.libraryjdbc.model.Book;

import java.util.Optional;

/**
 * @author Anatoliy Shikin
 */
public interface BookRepository {
    Optional<Book> findById(Long id);

    Book save(Book book);

    void deleteById(Long id);

    Book update(Book book);
}
