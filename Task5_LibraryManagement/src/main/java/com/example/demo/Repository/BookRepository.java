package com.example.demo.Repository;

import com.example.demo.Model.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<BookEntity, Integer> {
    List<BookEntity> findByAuthorNameIgnoreCase(String authorName);
    List<BookEntity> findByCategoryIgnoreCase(String category);
    List<BookEntity> findByAvailableCopiesGreaterThan(int copies);
    List<BookEntity> findByAvailableCopies(int copies);
}
