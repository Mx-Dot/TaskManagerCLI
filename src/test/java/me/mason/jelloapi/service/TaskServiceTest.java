package me.mason.jelloapi.service;

import me.mason.jelloapi.dto.task.TaskResponse;
import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.model.Task;
import me.mason.jelloapi.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    private TaskRepository taskRepository;
    private TaskService taskService;
    private CurrentUserService userService;

    @BeforeEach
    void setUp() {
        taskRepository = mock(TaskRepository.class);
        taskService = mock(TaskService.class);
        userService = mock(CurrentUserService.class);
    }

    @Test
    void getAllTasks() {
    }

    @Test
    void createTask() {
        final AppUser user = userService.getCurrentUser();

        when(taskRepository.existsByUserAndNameIgnoreCase(user, "Go Gym")).thenReturn(false);

        final Task task = new Task("Go Gym", user);
        when(taskRepository.save(task)).thenReturn(task);
        final TaskResponse result = taskService.createTask(user, " go GyM  ");
        final ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);

        verify(taskRepository).save(captor.capture());
        final Task savedTask = captor.getValue();
        assertEquals("Go Gym", savedTask.getName());
        assertEquals("Go Gym", result.name());
    }

    @Test
    void getTaskById() {
    }

    @Test
    void updateTask() {
    }

    @Test
    void toggleTaskCompletion() {
    }

    @Test
    void deleteTaskById() {
    }
}