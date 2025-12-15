import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class TodoItem {
    private int id;
    private String title;
    private String description;

    public TodoItem(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "[ID: " + id + "] " + title + " - " + description;
    }
}

public class TodoListApp {

    private static List<TodoItem> tasks = new ArrayList<>();
    private static int nextId = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewAllTasks();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== TO-DO LIST MANAGER =====");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("0. Exit");
        System.out.println("================================");
    }

    private static void addTask() {
        System.out.println("\n--- Add New Task ---");
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        TodoItem task = new TodoItem(nextId++, title, description);
        tasks.add(task);

        System.out.println("Task added successfully with ID: " + task.getId());
    }

    private static void viewAllTasks() {
        System.out.println("\n--- All Tasks ---");
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (TodoItem task : tasks) {
            System.out.println(task);
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

