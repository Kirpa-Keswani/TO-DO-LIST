import java.util.ArrayList;
import java.util.List;

public class ToDoList {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(String description) {
        tasks.add(new Task(description));
        System.out.println("Task added successfully.");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to display.");
            return;
        }
        int i = 1;
        for (Task task : tasks) {
            System.out.println(i++ + ". " + task);
        }
    }

    public void markTaskCompleted(int index) {
        if (index < 1 || index > tasks.size()) {
            System.out.println("Invalid task number.");
        } else {
            tasks.get(index - 1).markCompleted();
            System.out.println("Task marked as completed.");
        }
    }

    public void deleteTask(int index) {
        if (index < 1 || index > tasks.size()) {
            System.out.println("Invalid task number.");
        } else {
            tasks.remove(index - 1);
            System.out.println("Task deleted successfully.");
        }
    }
}
