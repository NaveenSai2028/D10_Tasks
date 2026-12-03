package com.example.demo.DAO;

import com.example.demo.Model.BookEntity;
import com.example.demo.Repository.BookRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class BookDAO {
    private final BookRepository repository;

    public BookDAO(BookRepository repository) {
        this.repository = repository;
    }

    public BookEntity save(BookEntity book) {
        return repository.save(book);
    }

    public List<BookEntity> findAll() {
        return repository.findAll();
    }

    public Optional<BookEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<BookEntity> findByAuthor(String authorName) {
        return repository.findByAuthorNameIgnoreCase(authorName);
    }

    public List<BookEntity> findByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<BookEntity> findAvailable() {
        return repository.findByAvailableCopiesGreaterThan(0);
    }

    public List<BookEntity> findUnavailable() {
        return repository.findByAvailableCopies(0);
    }
}
