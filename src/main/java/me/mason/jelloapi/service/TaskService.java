package me.mason.jelloapi.service;

import me.mason.jelloapi.dto.task.TaskResponse;
import me.mason.jelloapi.exception.BadRequestException;
import me.mason.jelloapi.exception.DuplicateResourceException;
import me.mason.jelloapi.mapping.TaskMapper;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.model.Task;
import me.mason.jelloapi.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    public TaskService(TaskRepository repository, TaskMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<TaskResponse> getAllTasks(AppUser user) {
        return repository.findAllByUser(user)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public TaskResponse createTask(AppUser user, String name) {
        final String trimmedName = name.trim();

        if (trimmedName.isEmpty()) {
            throw new BadRequestException("Task name cannot be blank");
        }

        if (repository.existsByUserAndNameIgnoreCase(user, trimmedName))
            throw new DuplicateResourceException("Task with name " + trimmedName + " already exists");

        final Task savedTask = repository.save(new Task(trimmedName, user));
        return mapper.toResponse(savedTask);
    }

    public Optional<TaskResponse> getTaskById(AppUser user, Long id) {
        return repository.findByUserAndId(user, id)
                .map(mapper::toResponse);
    }

    public Optional<TaskResponse> updateTask(AppUser user, Long id, String taskName, boolean completed) {
        final String trimmedName = taskName.trim();

        if (trimmedName.isEmpty()) {
            throw new BadRequestException("Task name cannot be blank");
        }
        return repository.findByUserAndId(user, id).map(task -> {
            final boolean nameExists = repository.existsByUserAndNameIgnoreCase(user, trimmedName) && !trimmedName.equals(task.getName());

            if (nameExists) throw new BadRequestException("Task with name " + trimmedName + " already exists");

            task.setName(trimmedName);
            task.setCompleted(completed);
            final Task updatedTask = repository.save(task);

            return mapper.toResponse(updatedTask);
        });
    }

    public Optional<TaskResponse> toggleTaskCompletion(AppUser user, Long id) {
        return repository.findByUserAndId(user, id)
                .map(task -> {
                    task.setCompleted(!task.getCompleted());
                    Task updatedTask = repository.save(task);
                    return mapper.toResponse(updatedTask);
                });
    }

    public boolean deleteTaskById(AppUser user, Long id) {
        final Optional<Task> task = repository.findByUserAndId(user, id);

        task.ifPresentOrElse(repository::delete, () -> {
            throw new BadRequestException("Task not found");
        });
        return true;
    }
}