package com.example.task;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Basic tests for the TaskService.
 */
public class TaskServiceTest {
    @Test
    public void testAddTaskAddsTask() {
        TaskService service = new TaskService();
        service.addTask("Test task", 1, "2025-01-01");
        assertEquals(1, service.getAllTasks().size(), "Task count should be 1 after adding a task");
    }

    @Test
    public void testRemoveTaskRemovesTask() {
        TaskService service = new TaskService();
        service.addTask("Test task", 1, "2025-01-01");
        service.removeTask("Test task");
        assertEquals(0, service.getAllTasks().size(), "Task count should be 0 after removal");
    }
}