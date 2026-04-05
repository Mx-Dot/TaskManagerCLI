package me.mason.manager;

import me.mason.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();
    private int taskIdCounter = 0;

    public TaskManager() {
    }

    public void addTask(String name) {
        tasks.add(new Task(taskIdCounter++, name, false));
    }

    public void deleteTask(int id) {
        tasks.removeIf(task -> task.id() == id);
    }

    public void getTask(int id) {
        tasks.stream().filter(task -> task.id() == id).findFirst().ifPresent(System.out::println);
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to view.");
            return;
        }
        tasks.forEach(System.out::println);
    }
}
