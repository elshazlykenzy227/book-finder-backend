
package com.example.book_finder_backend.service;

import com.example.book_finder_backend.model.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    public List<Book> getAllBooks() {
        return List.of(
                new Book(1L, "The Great Gatsby", "F. Scott Fitzgerald"),
                new Book(2L, "Little Women", "Louisa May Alcott")
        );
    }
}
