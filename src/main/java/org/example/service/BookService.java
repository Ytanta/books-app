package org.example.service;


import org.example.model.Book;
import org.example.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return repository.findById(id);
    }

    public void createBook(Book book) {
        repository.save(book);
    }

    public void updateBook(Book book) {
        repository.update(book);
    }

    public void deleteBook(Long id) {
        repository.delete(id);
    }
}