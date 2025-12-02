package com.example.smartstudy.service;

import com.example.smartstudy.model.Task;
import com.example.smartstudy.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAll() {
        return repo.findAll();
    }

    public Optional<Task> getById(Long id) {
        return repo.findById(id);
    }

    public Task save(Task task) {
        // No createdAt field anymore — just save directly
        return repo.save(task);
    }

    public Task update(Long id, Task updatedTask) {
        return repo.findById(id).map(task -> {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCategory(updatedTask.getCategory());
            task.setDifficulty(updatedTask.getDifficulty());
            task.setDeadline(updatedTask.getDeadline());
            task.setCompleted(updatedTask.isCompleted());
            return repo.save(task);
        }).orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    // Simple AI planner: prioritize tasks by deadline and difficulty
    public List<Task> generatePlan(LocalDateTime endTime, int totalMinutes) {
        List<Task> pending = repo.findAll().stream()
                .filter(t -> !t.isCompleted())
                .sorted(Comparator
                        .comparing(Task::getDeadline, Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparing(Task::getDifficulty))
                .collect(Collectors.toList());

        int allocated = 0;
        List<Task> plan = new ArrayList<>();
        for (Task t : pending) {
            if (allocated >= totalMinutes) break;
            plan.add(t);
            allocated += 30; // assume each task takes ~30 mins
        }
        return plan;
    }

    public long countCompleted() {
        return repo.findAll().stream().filter(Task::isCompleted).count();
    }
}
