
package com.example.book_finder_backend.repository;

import com.example.book_finder_backend.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface BookRepository
        extends JpaRepository<BookEntity, Long> {

    // Find books by author and allow sorting
    List<BookEntity> findByAuthorIgnoreCase(
            String author,
            Sort sort
    );
}
