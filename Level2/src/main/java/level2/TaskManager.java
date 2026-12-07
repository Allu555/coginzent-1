package level2;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<Task>();
    private int nextId = 1;
    private Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.run();
    }

    public void run() {
        int choice = 0;

        while (choice != 5) {
            showMenu();

            if (!input.hasNextInt()) {
                System.out.println("No more input, closing the program.");
                break;
            }

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    createTask();
                    break;
                case 2:
                    readTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    System.out.println("Closing the task manager.");
                    break;
                default:
                    System.out.println("Please enter a valid option from 1 to 5.");
            }
        }

        input.close();
    }

    void showMenu() {
        System.out.println();
        System.out.println("===== TASK MANAGER =====");
        System.out.println("1. Create a new task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Delete a task");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    void createTask() {
        System.out.println();
        input.nextLine();
        System.out.print("Enter the task title: ");
        String title = input.nextLine();

        System.out.print("Enter the task description: ");
        String description = input.nextLine();

        Task newTask = new Task(nextId, title, description, "Pending");
        tasks.add(newTask);
        nextId = nextId + 1;

        System.out.println("Task added with ID " + newTask.getId() + ".");
    }

    void readTasks() {
        System.out.println();
        if (tasks.isEmpty()) {
            System.out.println("There are no tasks in the list.");
            return;
        }

        System.out.println("--- Task List ---");
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            System.out.println(task.getId() + ". " + task.getTitle() + " [" + task.getStatus() + "]");
            System.out.println("   " + task.getDescription());
        }
        System.out.println("Total tasks: " + tasks.size());
    }

    void updateTask() {
        System.out.println();
        if (tasks.isEmpty()) {
            System.out.println("There are no tasks to update.");
            return;
        }

        System.out.print("Enter the task ID to update: ");
        int id = input.nextInt();
        Task task = findTask(id);

        if (task == null) {
            System.out.println("No task found with ID " + id + ".");
            return;
        }

        System.out.println("Current details: " + task.getTitle() + " [" + task.getStatus() + "]");
        input.nextLine();

        System.out.print("Enter the new title (press enter to keep the same): ");
        String title = input.nextLine();
        if (title.length() > 0) {
            task.setTitle(title);
        }

        System.out.print("Enter the new description (press enter to keep the same): ");
        String description = input.nextLine();
        if (description.length() > 0) {
            task.setDescription(description);
        }

        System.out.print("Mark as completed? (y/n): ");
        String answer = input.nextLine();
        if (answer.equalsIgnoreCase("y")) {
            task.markCompleted();
            System.out.println("Task marked as completed.");
        }

        System.out.println("Task " + id + " updated.");
    }

    void deleteTask() {
        System.out.println();
        if (tasks.isEmpty()) {
            System.out.println("There are no tasks to delete.");
            return;
        }

        System.out.print("Enter the task ID to delete: ");
        int id = input.nextInt();
        Task task = findTask(id);

        if (task == null) {
            System.out.println("No task found with ID " + id + ".");
            return;
        }

        tasks.remove(task);
        System.out.println("Task " + id + " deleted.");
        System.out.println("Remaining tasks: " + tasks.size());
    }

    Task findTask(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                return tasks.get(i);
            }
        }
        return null;
    }
}
