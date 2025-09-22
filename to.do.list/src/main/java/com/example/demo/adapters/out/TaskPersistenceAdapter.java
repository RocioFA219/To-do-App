package com.example.demo.adapters.out;

import com.example.demo.domain.Task;
import com.example.demo.ports.out.TaskRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Repository
public class TaskPersistenceAdapter implements TaskRepositoryPort {

    private final TaskJpaRepository taskJpaRepository;

    @Override
    public Task save(Task task){
        TaskEntity entity = mapToEntity(task);
        TaskEntity saved= taskJpaRepository.save(entity);
        return mapToDomain(saved);
    }
    @Override
    public List<Task> findAll(){
        return taskJpaRepository.findAll().stream()
                .map(this::mapToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Task> findById(Long id){
        return taskJpaRepository.findById(id)
                .map(this::mapToDomain);
    }
    @Override
    public Task update(Task task){
        TaskEntity entity = mapToEntity(task);
        TaskEntity saved = taskJpaRepository.save(entity);
        return mapToDomain(saved);
    }
    @Override
    public void deleteById(Long id){
        taskJpaRepository.deleteById(id);
    }

    //Metodo auxiliar: convierte de entity a domain
    private Task mapToDomain(TaskEntity entity){
        return new Task(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.isCompleted()
        );
    }
    private TaskEntity mapToEntity(Task task){
        TaskEntity entity = new TaskEntity();
        entity.setId(task.getId());
        entity.setTitle(task.getTitle());
        entity.setDescription(task.getDescription());
        entity.setCompleted(task.isCompleted());
        return entity;
    }
}
