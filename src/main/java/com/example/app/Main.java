package com.example.app;

/**
 * A simple entry point that demonstrates the use of UserService.
 */
public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.registerUser("Alice", "alice@example.com");
        System.out.println("Users: " + service.getAllUsers());
    }
}