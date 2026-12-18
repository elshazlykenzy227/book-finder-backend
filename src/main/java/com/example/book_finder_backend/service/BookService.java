
package com.example.book_finder_backend.service;

import com.example.book_finder_backend.model.Book;
import org.springframework.data.domain.Sort;
import com.example.book_finder_backend.entity.BookEntity;
import com.example.book_finder_backend.repository.BookRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {

        List<BookEntity> savedBooks = bookRepository.findAll(
                Sort.by("title").ascending()
        );


        List<Book> books = new ArrayList<>();

        for (BookEntity savedBook : savedBooks) {
            books.add(new Book(
                    savedBook.getId(),
                    savedBook.getTitle(),
                    savedBook.getAuthor()
            ));
        }

        return books;
    }

    public Book addBook(String title, String author) {

        BookEntity newBook = new BookEntity(title, author);

        BookEntity savedBook = bookRepository.save(newBook);

        return new Book(
                savedBook.getId(),
                savedBook.getTitle(),
                savedBook.getAuthor()
        );
    }
}
