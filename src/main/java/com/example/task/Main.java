package com.example.task;

/**
 * Demonstrates basic use of the TaskService.
 */
public class Main {
    public static void main(String[] args) {
        TaskService service = new TaskService();
        service.addTask("Write unit tests", 2, "2025-01-01");
        service.addTask("Refactor code", 1, "2025-02-01");
        System.out.println("Tasks: " + service.getAllTasks());
        service.removeTask("Write unit tests");
        System.out.println("After removal: " + service.getAllTasks());
    }
}