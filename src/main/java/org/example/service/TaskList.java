package org.example.service;

import org.example.model.Task;

public interface TaskList {
    Iterable<Task> findAll();
    Task findById(Long id);
    void createTask(String name, String description);
    void completeTask(Long id);
    void deleteTask(Long id);
}

