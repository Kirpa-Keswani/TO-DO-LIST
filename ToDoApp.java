import java.util.Scanner;

public class ToDoApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ToDoList todo = new ToDoList();

        while (true) {
            System.out.println("\n--- To-Do List ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }
            switch (choice) {
                case 1:
                    System.out.print("Enter task description: ");
                    String desc = sc.nextLine();
                    todo.addTask(desc);
                    break;
                case 2:
                    todo.viewTasks();
                    break;
                case 3:
                    System.out.print("Task number to mark completed: ");
                    int comp = Integer.parseInt(sc.nextLine());
                    todo.markTaskCompleted(comp);
                    break;
                case 4:
                    System.out.print("Task number to delete: ");
                    int del = Integer.parseInt(sc.nextLine());
                    todo.deleteTask(del);
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

