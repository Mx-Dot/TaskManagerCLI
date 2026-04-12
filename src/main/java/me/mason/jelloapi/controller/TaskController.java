package me.mason.jelloapi.controller;

import jakarta.validation.Valid;
import me.mason.jelloapi.dto.task.CreateTaskRequest;
import me.mason.jelloapi.dto.task.TaskResponse;
import me.mason.jelloapi.dto.task.UpdateTaskRequest;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.service.CurrentUserService;
import me.mason.jelloapi.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final CurrentUserService userService;

    public TaskController(TaskService taskService, CurrentUserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        final AppUser user = userService.getCurrentUser();
        final List<TaskResponse> tasks = taskService.getAllTasks(user);

        if (tasks.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody CreateTaskRequest request
    ) {
        final AppUser user = userService.getCurrentUser();
        final TaskResponse savedTask = taskService.createTask(user, request.name());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
            @PathVariable Long id,
            Authentication authentication
    ) {
        final AppUser user = userService.getCurrentUser();

        return taskService.getTaskById(user, id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTaskById(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request
    ) {
        final AppUser user = userService.getCurrentUser();

        return taskService.updateTask(user, id, request.name(), request.completed())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> toggleTaskCompletion(
            @PathVariable Long id
    ) {
        final AppUser user = userService.getCurrentUser();

        return taskService.toggleTaskCompletion(user, id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskById(
            @PathVariable Long id
    ) {
        final AppUser user = userService.getCurrentUser();
        final boolean deleted = taskService.deleteTaskById(user, id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
