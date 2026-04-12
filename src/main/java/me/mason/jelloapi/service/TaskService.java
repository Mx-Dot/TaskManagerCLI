package me.mason.jelloapi.service;

import me.mason.jelloapi.model.Task;
import me.mason.jelloapi.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task createTask(String name) {
        final String trimmedName = name.trim();

        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be blank");
        }

        if (repository.existsByNameIgnoreCase(trimmedName))
            throw new IllegalArgumentException("Task with name " + trimmedName + " already exists");

        final Task task = new Task(trimmedName);
        return repository.save(task);
    }

    public Optional<Task> getTaskById(Long id) {
        return repository.findById(id);
    }

    public Optional<Task> updateTask(Long id, String name, boolean completed) {
        final String trimmedName = name.trim();

        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be blank");
        }
        return repository.findById(id).map(task -> {
            repository.findByNameIgnoreCase(trimmedName).ifPresent(existing -> {
                if (!existing.getId().equals(id))
                    throw new IllegalArgumentException("Task with name " + trimmedName + " already exists");
            });

            task.setName(trimmedName);
            task.setCompleted(completed);
            return repository.save(task);
        });
    }

    public Optional<Task> toggleTaskCompletion(Long id) {
        return repository.findById(id).map(task -> {
            task.setCompleted(!task.getCompleted());
            return repository.save(task);
        });
    }

    public boolean deleteTaskById(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}