
package com.example.book_finder_backend.service;

import com.example.book_finder_backend.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>(List.of(
            new Book(1L, "The Great Gatsby", "F. Scott Fitzgerald"),
            new Book(2L, "Little Women", "Louisa May Alcott")
    ));

    private long nextId = 3L;

    public List<Book> getAllBooks() {
        return List.copyOf(books);
    }

    public Book addBook(String title, String author) {
        Book newBook = new Book(nextId++, title, author);
        books.add(newBook);
        return newBook;
    }
}
