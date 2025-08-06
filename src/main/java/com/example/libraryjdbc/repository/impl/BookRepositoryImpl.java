package com.example.libraryjdbc.repository.impl;

import com.example.libraryjdbc.model.Book;
import com.example.libraryjdbc.repository.BookRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author Anatoliy Shikin
 */
@Repository
public class BookRepositoryImpl implements BookRepository {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Book> rowMapper = ((rs, rowNum) -> new Book(
            rs.getLong("id"),
            rs.getString("title"),
            rs.getString("author"),
            rs.getInt("publication_year")
    ));

    public BookRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public Optional<Book> findById(Long id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        try {
            Book book = jdbcTemplate.queryForObject(sql, rowMapper, id);
            return Optional.of(book);
        }catch(EmptyResultDataAccessException exception){
            return Optional.empty();
        }
    }

    @Override
    public Book save(Book book) {
        String sql = "INSERT INTO books (title, author, publication_year) VALUES (?,?,?) RETURNING id";
        Long id = jdbcTemplate.queryForObject(
                sql, Long.class,
                book.getTitle(),
                book.getAuthor(),
                book.getPublicationYear()
        );
        book.setId(id);
        return book;
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM books WHERE id = ? RETURNING id";
        jdbcTemplate.queryForObject(sql, Long.class, id);
    }

    @Override
    public Book update(Book book) {
        String sql = "UPDATE books SET title=?, author=?, publication_year=? WHERE id=? RETURNING id";
        Long id = jdbcTemplate.queryForObject(
                sql,
                Long.class,
                book.getTitle(),
                book.getAuthor(),
                book.getPublicationYear(),
                book.getId()
        );
        book.setId(id);
        return book;
    }
}
