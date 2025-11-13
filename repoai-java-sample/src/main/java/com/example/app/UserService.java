package com.example.app;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Intentionally messy service with several code smells for RepoAI to refactor.
 */
public class UserService {

    // code smell: public mutable field
    public List<User> users = new ArrayList<>();

    // code smell: magic constants & poor logging
    private int maxUsers = 100;

    /**
     * Huge method doing validation, logging and persistence at once.
     */
    public void registerUser(String name, String email, int age, boolean isAdmin, String phone) {
        System.out.println("[DEBUG] " + LocalDateTime.now() + " - Starting user registration...");

        // validation (duplicated logic & no reuse)
        if (name == null || name.isBlank()) {
            System.out.println("Name cannot be empty");
            return;
        }
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email");
            return;
        }
        if (age < 0 || age > 150) {
            System.out.println("Unrealistic age");
            return;
        }
        if (users.size() >= maxUsers) {
            System.out.println("Too many users; cannot register more.");
            return;
        }

        // duplicated email check logic
        for (User existing : users) {
            if (existing.getEmail().equalsIgnoreCase(email)) {
                System.out.println("User with this email already exists.");
                return;
            }
        }

        User user = new User(name.trim(), email.trim(), age, isAdmin, phone);
        users.add(user);

        // more logging logic mixed in
        System.out.println("[INFO] User registered: " + user);
        System.out.println("[METRIC] total_users=" + users.size());
        System.out.println("[DEBUG] " + LocalDateTime.now() + " - Finished user registration.");
    }

    /**
     * Another method with copy-pasted validation logic.
     */
    public void unsafeBulkImport(List<User> newUsers) {
        if (newUsers == null) {
            System.out.println("Cannot import null list");
            return;
        }
        for (User u : newUsers) {
            if (u.getName() == null || u.getName().isBlank()) {
                System.out.println("Skipping user with empty name: " + u);
                continue;
            }
            if (u.getEmail() == null || !u.getEmail().contains("@")) {
                System.out.println("Skipping user with invalid email: " + u);
                continue;
            }
            if (users.size() >= maxUsers) {
                System.out.println("Reached max users; stopping import.");
                break;
            }
            users.add(u);
            System.out.println("[IMPORTED] " + u);
        }
    }

    public List<User> getAllUsers() {
        // code smell: returns internal mutable list directly
        return users;
    }

    public User findUserByEmail(String email) {
        if (email == null) {
            return null;
        }
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    // code smell: "utility" method with unclear responsibility
    public String exportUsersAsCsv(boolean includeHeader) {
        StringBuilder sb = new StringBuilder();
        if (includeHeader) {
            sb.append("name,email,age,admin,phone\n");
        }
        for (User u : users) {
            sb.append(u.getName()).append(',')
              .append(u.getEmail()).append(',')
              .append(u.getAge()).append(',')
              .append(u.isAdmin()).append(',')
              .append(u.getPhone() == null ? "" : u.getPhone())
              .append("\n");
        }
        return sb.toString();
    }
}
