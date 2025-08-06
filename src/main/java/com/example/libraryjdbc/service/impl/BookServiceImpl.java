package com.example.libraryjdbc.service.impl;

import com.example.libraryjdbc.exception.BookNotFoundException;
import com.example.libraryjdbc.model.Book;
import com.example.libraryjdbc.repository.BookRepository;
import com.example.libraryjdbc.service.BookService;
import org.springframework.stereotype.Service;

/**
 * @author Anatoliy Shikin
 */
@Service

public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book findById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }

    @Override
    public Book create(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book update(Book book) {
        findById(book.getId());
        return bookRepository.update(book);
    }

    @Override
    public void delete(Long id) {
        findById(id);
        bookRepository.deleteById(id);
    }
}
