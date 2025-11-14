package com.example.task;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Service for managing tasks. Intentionally simple with a few code smells for refactoring practice.
 */
public class TaskService {

    // code smell: public mutable field exposes internal state
    public List<Task> tasks = new ArrayList<>();

    // maximum number of tasks allowed
    private int maxTasks = 5;

    /**
     * Adds a new task after basic validation. Performs all logic in one method.
     *
     * @param description task description
     * @param priority    task priority (must be positive)
     * @param dueDate     task due date in ISO format (yyyy-mm-dd)
     */
    public void addTask(String description, int priority, String dueDate) {
        // validate inputs
        if (description == null || description.isBlank()) {
            System.out.println("Description cannot be empty");
            return;
        }
        if (priority <= 0) {
            System.out.println("Priority must be positive");
            return;
        }
        if (tasks.size() >= maxTasks) {
            System.out.println("Maximum number of tasks reached");
            return;
        }
        // check for duplicate description
        for (Task existing : tasks) {
            if (existing.getDescription().equalsIgnoreCase(description)) {
                System.out.println("Task with this description already exists");
                return;
            }
        }
        tasks.add(new Task(description.trim(), priority, dueDate));
        System.out.println("Task added: " + description);
    }

    /**
     * Removes a task by its description. Shows simple removal logic.
     *
     * @param description description of task to remove
     */
    public void removeTask(String description) {
        if (description == null) {
            return;
        }
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task t = iterator.next();
            if (t.getDescription().equalsIgnoreCase(description)) {
                iterator.remove();
                System.out.println("Removed task: " + description);
                return;
            }
        }
        System.out.println("Task not found: " + description);
    }

    /**
     * Returns all tasks. Exposes internal mutable list directly.
     *
     * @return list of tasks
     */
    public List<Task> getAllTasks() {
        return tasks;
    }
}