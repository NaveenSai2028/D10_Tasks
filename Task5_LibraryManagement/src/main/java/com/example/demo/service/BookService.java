package com.example.demo.service;

import com.example.demo.DAO.BookDAO;
import com.example.demo.Model.BookEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookDAO dao;

    public BookService(BookDAO dao) {
        this.dao = dao;
    }

    public BookEntity addBook(BookEntity book) {
        if (book.getTotalCopies() < 0 || book.getAvailableCopies() < 0 || book.getAvailableCopies() > book.getTotalCopies()) {
            throw new IllegalArgumentException("Available copies must be between 0 and total copies");
        }
        return dao.save(book);
    }

    public List<BookEntity> getAllBooks() {
        return dao.findAll();
    }

    public BookEntity getBookById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with ID: " + id));
    }

    public BookEntity updateBook(int id, BookEntity updated) {
        if (updated.getTotalCopies() < 0 || updated.getAvailableCopies() < 0 || updated.getAvailableCopies() > updated.getTotalCopies()) {
            throw new IllegalArgumentException("Available copies must be between 0 and total copies");
        }
        BookEntity existing = getBookById(id);
        existing.setBookTitle(updated.getBookTitle());
        existing.setAuthorName(updated.getAuthorName());
        existing.setCategory(updated.getCategory());
        existing.setPublisher(updated.getPublisher());
        existing.setPrice(updated.getPrice());
        existing.setTotalCopies(updated.getTotalCopies());
        existing.setAvailableCopies(updated.getAvailableCopies());
        return dao.save(existing);
    }

    public void deleteBook(int id) {
        BookEntity existing = getBookById(id);
        if (existing.getAvailableCopies() < existing.getTotalCopies()) {
            throw new IllegalArgumentException("Cannot delete book while copies are currently issued");
        }
        dao.deleteById(id);
    }

    public List<BookEntity> getByAuthor(String authorName) {
        return dao.findByAuthor(authorName);
    }

    public List<BookEntity> getByCategory(String category) {
        return dao.findByCategory(category);
    }

    public List<BookEntity> getAvailableBooks() {
        return dao.findAvailable();
    }

    public List<BookEntity> getUnavailableBooks() {
        return dao.findUnavailable();
    }
}
