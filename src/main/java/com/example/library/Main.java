package com.example.library;

/**
 * Simple entry point demonstrating BookService.
 */
public class Main {
    public static void main(String[] args) {
        BookService service = new BookService();
        service.addBook("Clean Code", "Robert C. Martin", 2008);
        service.addBook("Effective Java", "Joshua Bloch", 2018);
        System.out.println("Books: " + service.getAllBooks());
        service.removeBook("Clean Code");
        System.out.println("After removal: " + service.getAllBooks());
    }
}
