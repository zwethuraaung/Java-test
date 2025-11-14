package com.example.task;

/**
 * Simple immutable task model.
 */
public class Task {
    private final String description;
    private final int priority;
    private final String dueDate;

    public Task(String description, int priority, String dueDate) {
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    public String getDueDate() {
        return dueDate;
    }

    @Override
    public String toString() {
        return "Task{description='" + description + "', priority=" + priority + ", dueDate='" + dueDate + "'}";
    }
}