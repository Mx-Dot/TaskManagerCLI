package me.mason;

import me.mason.manager.TaskManager;

import java.util.Scanner;

public class Main {
    static void main() {
        final Scanner scanner = new Scanner(System.in);
        final TaskManager taskManager = new TaskManager();
        final String[] commands = {"add", "delete", "get", "view", "exit"};

        while (true) {
            System.out.println("----------- Task Manager -----------");
            System.out.println("List of commands: " + String.join(", ", commands));

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task name: ");
                    String taskName = scanner.nextLine();
                    taskManager.addTask(taskName);
                    break;
                case 2:
                    System.out.print("Enter task ID to delete: ");
                    int taskId = scanner.nextInt();
                    taskManager.deleteTask(taskId);
                    break;
                case 3:
                    System.out.print("Enter task ID to get: ");
                    int id = scanner.nextInt();
                    taskManager.getTask(id);
                    break;
                case 4:
                    taskManager.viewTasks();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
