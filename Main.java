import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int choice = 0;
        while (choice != 5) {
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1) {
                manager.addTask(scanner);
            
            } else if (choice == 2) {
                manager.viewTasks();

            } else if (choice == 3) {
               manager.completeTask(scanner);

            } else if (choice == 4) {
               manager.deleteTask(scanner);

            } else if (choice == 5) {

                System.out.println("Exiting...");

            } else {

                System.out.println("Invalid choice. Please try again.");

          }
        }
        scanner.close();
    }
}