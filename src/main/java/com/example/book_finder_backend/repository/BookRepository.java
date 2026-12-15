
package com.example.book_finder_backend.repository;

import com.example.book_finder_backend.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

}
