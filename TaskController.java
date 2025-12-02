package com.example.smartstudy.controller;

import com.example.smartstudy.model.Task;
import com.example.smartstudy.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // ✅ Get all tasks
    @GetMapping
    public List<Task> getAll() {
        return service.getAll();
    }

    // ✅ Get one by ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        Optional<Task> task = service.getById(id);
        return task.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // ✅ Create new task
    @PostMapping
    public Task create(@RequestBody Task task) {
        return service.save(task);
    }

    // ✅ Update existing task (edit title, category, difficulty, deadline, completed)
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody Task updatedTask) {
        try {
            Task task = service.update(id, updatedTask);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ Delete task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    // ✅ Mark a task as completed
    @PutMapping("/{id}/complete")
    public ResponseEntity<Task> markTaskComplete(@PathVariable Long id) {
        Optional<Task> optionalTask = service.getById(id);

        if (optionalTask.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Task task = optionalTask.get();
        task.setCompleted(true);
        service.save(task);

        return ResponseEntity.ok(task);
    }

}
