package com.example.demo.ports.in;

import com.example.demo.domain.Task;

import java.util.List;

public interface TaskUseCase {
    Task createTask(String title,String description);
    List<Task> getAllTasks();
    Task findById(Long id);
    Task update(Long id,String title, String description);
    void deleteById(Long id);
    Task markAsCompleted(Long id);
}
