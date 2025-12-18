import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Todo..
class TodoItem {
    private int id;
    private String title;
    private String description;
    private boolean completed;

    public TodoItem(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = false; // default: pending
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        String status = completed ? "COMPLETED" : "PENDING";
        return "[ID: " + id + "] (" + status + ") " + title + " - " + description;
    }
}

public class TodoListApp {

    private static List<TodoItem> tasks = new ArrayList<>();
    private static int nextId = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args)
      {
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
                case 3:
                    viewPendingTasks();
                    break;
                case 4:
                    markTaskCompleted();
                    break;
                case 5:
                    deleteTask();
                    break;
                case 6:
                    editTask();
                    break;
                case 0:
                    // no exit message (as you prefer)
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
        System.out.println("3. View Pending Tasks");
        System.out.println("4. Mark Task as Completed");
        System.out.println("5. Delete Task");
        System.out.println("6. Edit Task");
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

    private static void viewPendingTasks() {
        System.out.println("\n--- Pending Tasks ---");
        boolean found = false;

        for (TodoItem task : tasks) {
            if (!task.isCompleted()) {
                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending tasks. Good job!");
        }
    }

    private static void markTaskCompleted() {
        System.out.println("\n--- Mark Task as Completed ---");
        int id = readInt("Enter Task ID to mark as completed: ");

        TodoItem toComplete = null;
        for (TodoItem task : tasks) {
            if (task.getId() == id) {
                toComplete = task;
                break;
            }
        }

        if (toComplete != null) {
            if (toComplete.isCompleted()) {
                System.out.println("Task is already marked as completed.");
            } else {
                toComplete.markCompleted();
                System.out.println("Task with ID " + id + " marked as completed.");
            }
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    private static void deleteTask() {
        System.out.println("\n--- Delete Task ---");
        int id = readInt("Enter Task ID to delete: ");

        TodoItem toRemove = null;
        for (TodoItem task : tasks) {
            if (task.getId() == id) {
                toRemove = task;
                break;
            }
        }

        if (toRemove != null) {
            tasks.remove(toRemove);
            System.out.println("Task with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    private static void editTask() {
        System.out.println("\n--- Edit Task ---");
        int id = readInt("Enter Task ID to edit: ");

        TodoItem toEdit = null;
        for (TodoItem task : tasks) {
            if (task.getId() == id) {
                toEdit = task;
                break;
            }
        }

        if (toEdit == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter new title (leave empty to keep same): ");
        String newTitle = scanner.nextLine();
        if (!newTitle.trim().isEmpty()) {
            toEdit.setTitle(newTitle);
        }

        System.out.print("Enter new description (leave empty to keep same): ");
        String newDesc = scanner.nextLine();
        if (!newDesc.trim().isEmpty()) {
            toEdit.setDescription(newDesc);
        }

        System.out.println("Task updated successfully.");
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

