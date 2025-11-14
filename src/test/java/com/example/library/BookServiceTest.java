package com.example.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Basic tests for BookService.
 */
public class BookServiceTest {

    @Test
    public void testAddBookAddsBook() {
        BookService service = new BookService();
        service.addBook("Test Book", "Author", 2020);
        assertEquals(1, service.getAllBooks().size(), "Book count should be 1 after adding a book");
    }

    @Test
    public void testRemoveBookRemovesBook() {
        BookService service = new BookService();
        service.addBook("Test Book", "Author", 2020);
        service.removeBook("Test Book");
        assertEquals(0, service.getAllBooks().size(), "Book count should be 0 after removal");
    }
}
