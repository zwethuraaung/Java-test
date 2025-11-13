package com.example.app;

import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        UserService userService = new UserService();

        System.out.println("=== RepoAI Refactor Sample ===");
        System.out.println("This is intentionally messy code for refactoring experiments.");
        System.out.println();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = SCANNER.nextLine();
            switch (choice) {
                case "1" -> registerUserFlow(userService);
                case "2" -> listUsersFlow(userService);
                case "3" -> findUserFlow(userService);
                case "0" -> running = false;
                default -> System.out.println("Unknown option, try again.");
            }
        }

        System.out.println("Bye.");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) Register user");
        System.out.println("2) List users");
        System.out.println("3) Find user by email");
        System.out.println("0) Exit");
        System.out.print("Choice: ");
    }

    private static void registerUserFlow(UserService userService) {
        System.out.print("Name: ");
        String name = SCANNER.nextLine();
        System.out.print("Email: ");
        String email = SCANNER.nextLine();
        System.out.print("Age: ");
        String ageStr = SCANNER.nextLine();
        System.out.print("Is admin? (true/false): ");
        String isAdminStr = SCANNER.nextLine();
        System.out.print("Phone (optional): ");
        String phone = SCANNER.nextLine();

        try {
            int age = Integer.parseInt(ageStr);
            boolean isAdmin = Boolean.parseBoolean(isAdminStr);

            userService.registerUser(name, email, age, isAdmin, phone);
        } catch (NumberFormatException e) {
            System.out.println("Invalid age. Must be a number.");
        }
    }

    private static void listUsersFlow(UserService userService) {
        System.out.println("--- Users ---");
        for (User user : userService.getAllUsers()) {
            System.out.println(user);
        }
    }

    private static void findUserFlow(UserService userService) {
        System.out.print("Email to search: ");
        String email = SCANNER.nextLine();
        User user = userService.findUserByEmail(email);
        if (user == null) {
            System.out.println("No user found.");
        } else {
            System.out.println("Found: " + user);
        }
    }
}
