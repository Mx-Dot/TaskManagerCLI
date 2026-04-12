package me.mason.jelloapi.service;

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

    @BeforeEach
    void setUp() {
        taskRepository = mock(TaskRepository.class);
        taskService = new TaskService(taskRepository);
    }

    @Test
    void getAllTasks() {
    }

    @Test
    void createTask() {
        when(taskRepository.existsByNameIgnoreCase("Go Gym")).thenReturn(false);

        final Task task = new Task("Go Gym");
        when(taskRepository.save(task)).thenReturn(task);
        final Task result = taskService.createTask(" go GyM  ");
        final ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);

        verify(taskRepository).save(captor.capture());
        final Task savedTask = captor.getValue();
        assertEquals("Go Gym", savedTask.getName());
        assertEquals("Go Gym", result.getName());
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