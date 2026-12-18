package com.example.book_finder_backend.controller;

import com.example.book_finder_backend.dto.CreateBookRequest;
import com.example.book_finder_backend.model.Book;
import com.example.book_finder_backend.service.BookService;

import com.example.book_finder_backend.dto.OpenLibraryBook;
import com.example.book_finder_backend.service.OpenLibraryService;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;
    private final OpenLibraryService openLibraryService;

    public BookController(
            BookService bookService,
            OpenLibraryService openLibraryService
    ) {
        this.bookService = bookService;
        this.openLibraryService = openLibraryService;
    }


    @GetMapping
    public List<Book> getBooks(
            @RequestParam(required = false) String author
    ) {
        return bookService.getAllBooks(author);
    }



    @GetMapping("/search")
    public List<OpenLibraryBook> searchBooks(
            @RequestParam String title
    ) {
        return openLibraryService.searchByTitle(title);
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
