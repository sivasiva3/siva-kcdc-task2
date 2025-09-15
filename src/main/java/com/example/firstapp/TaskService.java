package com.example.firstapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1; 

    public TaskService() {
        // Add some sample tasks for testing
        addTask(new Task(0, "Sample Task 1", "PENDING"));
        addTask(new Task(0, "Sample Task 2", "IN_PROGRESS"));
        System.out.println("TaskService initialized with sample tasks");
    }

    public Task addTask(Task task) {
        task.setTaskId(nextId++);
        tasks.add(task);
        System.out.println("Added: " + task);
        System.out.println("Total tasks: " + tasks.size());
        return task;
    }

    public List<Task> getAllTasks() {
        System.out.println("Returning all tasks: " + tasks.size() + " tasks");
        return new ArrayList<>(tasks);
    }

    public Task updateStatus(int taskId, String status) {
        System.out.println("Updating task " + taskId + " to status: " + status);
        Optional<Task> taskOptional = tasks.stream()
                .filter(t -> t.getTaskId() == taskId)
                .findFirst();
        if (taskOptional.isPresent()) {
            Task task = taskOptional.get();
            task.setStatus(status);
            System.out.println("Updated: " + task);
            return task;
        }
        System.out.println("Task not found with ID: " + taskId);
        return null;
    }
    
    public Task getTaskById(int taskId) {
        return tasks.stream()
                .filter(t -> t.getTaskId() == taskId)
                .findFirst()
                .orElse(null);
    }
    
    // Helper method to clear all tasks (for testing)
    public void clearAllTasks() {
        tasks.clear();
        nextId = 1;
        System.out.println("All tasks cleared");
    }
}