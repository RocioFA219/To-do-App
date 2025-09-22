package com.example.demo.application;

import com.example.demo.domain.Task;
import com.example.demo.ports.in.TaskUseCase;
import com.example.demo.ports.out.TaskRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService implements TaskUseCase {

    private final TaskRepositoryPort taskRepositoryPort;

    @Override
    public Task createTask(String title, String description) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío"); //
        }
        Task task = new Task(null, title, description,false);
        return taskRepositoryPort.save(task);
    }
    @Override
    public List<Task> getAllTasks(){
        return taskRepositoryPort.findAll();
    }
    @Override
    public Task findById(Long id){
        return taskRepositoryPort.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Tarea no encontrada"));
    }
    @Override
    public Task update(Long id, String title, String description){
        //Buscamos si existe la tarea
        Task existing = taskRepositoryPort.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Tarea no encontrada con Id: " +id));
        //Actualizamos campos
        existing.setTitle(title);
        existing.setDescription(description);
        //Guardamos y devolvemos
    return taskRepositoryPort.save(existing);
    }
    @Override
    public Task markAsCompleted(Long id){
        Task task = findById(id);
        task.setCompleted(true);
        return taskRepositoryPort.save(task);
    }
    @Override
    public void deleteById(Long id){
        taskRepositoryPort.deleteById(id);
    }

}
