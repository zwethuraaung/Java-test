package com.example.app;

import java.util.ArrayList;
import java.util.List;

/**
 * Service for managing users.  Intentionally includes a few simple
 * code smells for refactoring exercises.
 */
public class UserService {

    // code smell: public mutable field
    public List<User> users = new ArrayList<>();

    // simple business rule: maximum number of users allowed
    private int maxUsers = 10;

    /**
     * Registers a new user after some basic validation.  Currently does
     * everything in one method.
     *
     * @param name the user's name
     * @param email the user's email
     */
    public void registerUser(String name, String email) {
        // basic validation
        if (name == null || name.isBlank()) {
            System.out.println("Name cannot be empty");
            return;
        }
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email");
            return;
        }
        if (users.size() >= maxUsers) {
            System.out.println("Too many users; cannot register more.");
            return;
        }
        // duplicate email check
        for (User existing : users) {
            if (existing.getEmail().equalsIgnoreCase(email)) {
                System.out.println("User with this email already exists.");
                return;
            }
        }
        users.add(new User(name.trim(), email.trim()));
        System.out.println("User registered: " + name);
    }

    /**
     * Returns all users.
     * Warning: exposes internal mutable list directly.
     *
     * @return the list of users
     */
    public List<User> getAllUsers() {
        return users;
    }
}