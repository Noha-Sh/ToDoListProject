import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(Scanner scanner) {
        System.out.println("Enter a task to add:");
        Task task = new Task(scanner.nextLine());

        if (task.title.isEmpty()) {
            System.out.println("Task cannot be empty. Please enter a valid task.");
        } 
        for (Task t : tasks ) {
            if (t.title.equals((task.title))) {
                System.out.println("Task already exists. Please enter a different task.");
                return;   
        } }

            tasks.add(task);
            System.out.println("Task added: " + task.title);
        }
    

    public void viewTasks() {
        System.out.println("Tasks:");
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).completed) {
                    System.out.println((i + 1) + ": [Completed] " + tasks.get(i).title);
                } else {      
                System.out.println((i + 1) + ": " + tasks.get(i).title);
            
        }
    }}}

    public void completeTask(Scanner scanner) {
        System.out.println("Enter the number of the task to mark as complete:");
        int taskNumber = scanner.nextInt();
        if (taskNumber >= 1 && taskNumber <= tasks.size() && tasks.get(taskNumber - 1).completed) {
            System.out.println("Task " + taskNumber + " is already marked as complete.");
        } else if (taskNumber >= 1 && taskNumber <= tasks.size()) {
            tasks.get(taskNumber - 1).completed = true;
            System.out.println("Task " + taskNumber + " marked as complete.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    public void deleteTask(Scanner scanner) {
        System.out.println("Enter the number of the task to delete:");
        int taskIndex = scanner.nextInt();
        if (taskIndex >= 1 && taskIndex <= tasks.size()) {
            Task removedTask = tasks.remove(taskIndex - 1);
            System.out.println("Task deleted: " + removedTask.title);
        } else {
            System.out.println("Invalid task number.");
        }
    }
}