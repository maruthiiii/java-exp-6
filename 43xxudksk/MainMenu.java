import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Lambda & Stream Operations ===");
            System.out.println("1. Sort Employees (Part A)");
            System.out.println("2. Filter Students (Part B)");
            System.out.println("3. Product Analytics (Part C)");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> partA.EmployeeSorter.main(null);
                case 2 -> partB.StudentFilter.main(null);
                case 3 -> partC.ProductAnalytics.main(null);
                case 4 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
