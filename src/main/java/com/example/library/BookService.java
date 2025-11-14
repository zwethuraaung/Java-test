package com.example.library;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Service for managing books in a tiny in-memory library.
 * Intentionally simple with a few code smells for refactoring practice.
 */
public class BookService {

    // code smell: public mutable field exposes internal list
    public List<Book> books = new ArrayList<>();

    // simple business rule: maximum number of books allowed
    private int maxBooks = 10;

    /**
     * Adds a new book after basic validation and duplicate check.
     * Everything is done in one method on purpose.
     */
    public void addBook(String title, String author, int year) {
        // validation
        if (title == null || title.isBlank()) {
            System.out.println("Title cannot be empty");
            return;
        }
        if (author == null || author.isBlank()) {
            System.out.println("Author cannot be empty");
            return;
        }
        if (year < 0) {
            System.out.println("Year cannot be negative");
            return;
        }
        if (books.size() >= maxBooks) {
            System.out.println("Maximum number of books reached");
            return;
        }

        // duplicate check (by title only)
        for (Book existing : books) {
            if (existing.getTitle().equalsIgnoreCase(title)) {
                System.out.println("A book with this title already exists");
                return;
            }
        }

        Book book = new Book(title.trim(), author.trim(), year);
        books.add(book);
        System.out.println("Book added: " + book);
    }

    /**
     * Removes a book by its title.
     */
    public void removeBook(String title) {
        if (title == null) {
            return;
        }
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book b = iterator.next();
            if (b.getTitle().equalsIgnoreCase(title)) {
                iterator.remove();
                System.out.println("Removed book: " + title);
                return;
            }
        }
        System.out.println("Book not found: " + title);
    }

    /**
     * Returns all books.
     * WARNING: exposes internal mutable list directly.
     */
    public List<Book> getAllBooks() {
        return books;
    }
}
