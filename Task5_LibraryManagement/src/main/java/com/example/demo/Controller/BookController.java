package com.example.demo.Controller;

import com.example.demo.Model.BookEntity;
import com.example.demo.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody BookEntity book) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.addBook(book));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<BookEntity> getAll() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.getBookById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody BookEntity book) {
        try {
            return ResponseEntity.ok(service.updateBook(id, book));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        try {
            service.deleteBook(id);
            return ResponseEntity.ok("Book deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/author/{authorName}")
    public List<BookEntity> getByAuthor(@PathVariable String authorName) {
        return service.getByAuthor(authorName);
    }

    @GetMapping("/category/{category}")
    public List<BookEntity> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/available")
    public List<BookEntity> getAvailable() {
        return service.getAvailableBooks();
    }

    @GetMapping("/unavailable")
    public List<BookEntity> getUnavailable() {
        return service.getUnavailableBooks();
    }
}
