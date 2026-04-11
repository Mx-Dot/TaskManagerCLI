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
        Task task = new Task(name);
        return repository.save(task);
    }

    public Optional<Task> getTaskById(Long id) {
        return repository.findById(id);
    }

    public Optional<Task> updateTask(Long id, String name, boolean completed) {
        return repository.findById(id).map(task -> {
            task.setName(name);
            task.setCompleted(completed);
            return repository.save(task);
        });
    }

    public Optional<Task> toggleTaskCompletion(Long id) {
        return repository.findById(id).map(task -> {
            task.setCompleted(!task.isCompleted());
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