package com.example.demo.ports.out;

import com.example.demo.adapters.out.TaskEntity;
import com.example.demo.domain.Task;

import java.util.List;
import java.util.Optional;

//Define que operaciones necesita el dominio del exterior.
public interface TaskRepositoryPort {
    Task save(Task task);
    List<Task> findAll();
    Optional<Task> findById(Long id);
    Task update(Task task);
    void deleteById(Long id);
}
