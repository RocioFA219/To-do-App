package com.example.demo.adapters.in;

import com.example.demo.domain.Task;
import com.example.demo.dto.CreateTaskRequest;
import com.example.demo.ports.in.TaskUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskUseCase taskUseCase;
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody CreateTaskRequest request){
        Task task = taskUseCase.createTask(request.title(),request.description());
        return ResponseEntity.ok(task);
    }
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        List<Task> task = taskUseCase.getAllTasks();
      return ResponseEntity.ok(task);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Task> findById(@PathVariable Long id){
        Task task = taskUseCase.findById(id);
        return ResponseEntity.ok(task);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id,@RequestBody CreateTaskRequest request){
        Task task = taskUseCase.update(id,request.title(), request.description());
        return ResponseEntity.ok(task);
    }
    @PutMapping("/{id}/completed")
    public ResponseEntity<Task> markAsCompleted(@PathVariable Long id){
        Task task = taskUseCase.markAsCompleted(id);
        return ResponseEntity.ok(task);
    }
    @DeleteMapping("/{id}")
    void deleteById(@PathVariable Long id){
       taskUseCase.deleteById(id);
    }
}
