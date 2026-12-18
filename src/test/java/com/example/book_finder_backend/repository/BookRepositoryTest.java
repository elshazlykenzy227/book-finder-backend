
package com.example.book_finder_backend.repository;

import com.example.book_finder_backend.entity.BookEntity;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:bookfinder_test;DB_CLOSE_DELAY=-1",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void savesAndFindsBook() {

        // Create a new book
        BookEntity book = new BookEntity(
                "The Hobbit",
                "J. R. R. Tolkien"
        );

        // Save it to the test database
        BookEntity savedBook = bookRepository.saveAndFlush(book);

        // Check that the database assigned an ID
        assertNotNull(savedBook.getId());

        // Retrieve the book using its ID
        BookEntity foundBook = bookRepository
                .findById(savedBook.getId())
                .orElseThrow();

        // Verify the saved information
        assertEquals("The Hobbit", foundBook.getTitle());
        assertEquals("J. R. R. Tolkien", foundBook.getAuthor());
    }


    @Test
    void findsBooksByAuthorIgnoringCase() {

        // Add two books with different authors
        BookEntity book1 = new BookEntity(
                "Harry Potter",
                "J. K. Rowling"
        );

        BookEntity book2 = new BookEntity(
                "The Hobbit",
                "J. R. R. Tolkien"
        );

        // Save both books to our test database
        bookRepository.saveAndFlush(book1);
        bookRepository.saveAndFlush(book2);

        // Search using lowercase letters
        List<BookEntity> results =
                bookRepository.findByAuthorIgnoreCase(
                        "j. k. rowling",
                        Sort.by("title").ascending()
                );

        // Check that exactly one book was returned
        assertEquals(1, results.size());

        // Check that the correct book was returned
        assertEquals("Harry Potter", results.get(0).getTitle());
    }

}
