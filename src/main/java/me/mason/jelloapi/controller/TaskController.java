package me.mason.jelloapi.controller;

import jakarta.validation.Valid;
import me.mason.jelloapi.dto.task.CreateTaskRequest;
import me.mason.jelloapi.dto.task.UpdateTaskRequest;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.model.Task;
import me.mason.jelloapi.service.AppUserDetailsService;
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
    private final AppUserDetailsService userService;

    public TaskController(TaskService taskService, AppUserDetailsService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(Authentication authentication) {
        final AppUser user = userService.findByUsername(authentication.getName());
        final List<Task> tasks = taskService.getAllTasks(user);

        if (tasks.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(
            @Valid @RequestBody CreateTaskRequest request,
            Authentication authentication
    ) {
        final AppUser user = userService.findByUsername(authentication.getName());
        final Task savedTask = taskService.createTask(user, request.name());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(
            @PathVariable Long id,
            Authentication authentication
    ) {
        final AppUser user = userService.findByUsername(authentication.getName());

        return taskService.getTaskById(user, id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTaskById(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request,
            Authentication authentication
    ) {
        final AppUser user = userService.findByUsername(authentication.getName());

        return taskService.updateTask(user, id, request.name(), request.completed())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Task> toggleTaskCompletion(
            @PathVariable Long id,
            Authentication authentication
    ) {
        final AppUser user = userService.findByUsername(authentication.getName());

        return taskService.toggleTaskCompletion(user, id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskById(
            @PathVariable Long id,
            Authentication authentication
    ) {
        final AppUser user = userService.findByUsername(authentication.getName());
        final boolean deleted = taskService.deleteTaskById(user, id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
