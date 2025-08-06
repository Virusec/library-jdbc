package com.example.libraryjdbc.service;

import com.example.libraryjdbc.model.Book;

/**
 * @author Anatoliy Shikin
 */
public interface BookService {
    Book findById(Long id);

    Book create(Book book);

    Book update(Book book);

    void delete(Long id);
}
