package com.example.book_finder_backend.controller;

import com.example.book_finder_backend.dto.CreateBookRequest;
import com.example.book_finder_backend.model.Book;
import com.example.book_finder_backend.service.BookService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getBooks() {
        return bookService.getAllBooks();
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book addBook(@Valid @RequestBody CreateBookRequest request) {
        return bookService.addBook(
                request.title(),
                request.author()
        );
    }
}
