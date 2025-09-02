package org.example.repository;

import org.example.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Book> rowMapper = (rs, rowNum) ->
            new Book(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getInt("publication_year")
            );

    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Book> findAll() {
        return jdbcTemplate.query("SELECT * FROM books", rowMapper);
    }

    public Optional<Book> findById(Long id) {
        List<Book> result = jdbcTemplate.query("SELECT * FROM books WHERE id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    public int save(Book book) {
        return jdbcTemplate.update(
                "INSERT INTO books(title, author, publication_year) VALUES (?, ?, ?)",
                book.getTitle(), book.getAuthor(), book.getPublicationYear()
        );
    }

    public int update(Book book) {
        return jdbcTemplate.update(
                "UPDATE books SET title = ?, author = ?, publication_year = ? WHERE id = ?",
                book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getId()
        );
    }

    public int delete(Long id) {
        return jdbcTemplate.update("DELETE FROM books WHERE id = ?", id);
    }
}