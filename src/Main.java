import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int choice;

        do {
            System.out.println("\n===== TO-DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine(); // Clear the Enter key

            switch (choice) {

                case 1:
                    System.out.print("Enter task: ");
                    String task = input.nextLine();
                    manager.addTask(task);
                    break;

                case 2:
                    manager.viewTasks();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 3);

        input.close();
    }
}