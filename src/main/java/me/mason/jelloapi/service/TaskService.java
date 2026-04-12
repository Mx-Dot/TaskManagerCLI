package me.mason.jelloapi.service;

import me.mason.jelloapi.model.AppUser;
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

    public List<Task> getAllTasks(AppUser user) {
        return repository.findAll();
    }

    public Task createTask(AppUser user, String name) {
        final String trimmedName = name.trim();

        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be blank");
        }

        if (repository.existsByNameIgnoreCase(trimmedName))
            throw new IllegalArgumentException("Task with name " + trimmedName + " already exists");

        final Task task = new Task(trimmedName);
        return repository.save(task);
    }

    public Optional<Task> getTaskById(AppUser user, Long id) {
        return repository.findById(id);
    }

    public Optional<Task> updateTask(AppUser user, Long id, String taskName, boolean completed) {
        final String trimmedName = taskName.trim();

        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("Task name cannot be blank");
        }
        return repository.findById(id).map(task -> {
            repository.findByUserAndId(user, id).ifPresent(existing -> {
                if (!existing.getName().equalsIgnoreCase(trimmedName))
                    throw new IllegalArgumentException("Task with name " + trimmedName + " already exists");
            });

            task.setName(trimmedName);
            task.setCompleted(completed);
            return repository.save(task);
        });
    }

    public Optional<Task> toggleTaskCompletion(AppUser user, Long id) {
        return repository.findById(id).map(task -> {
            task.setCompleted(!task.getCompleted());
            return repository.save(task);
        });
    }

    public boolean deleteTaskById(AppUser user, Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}