
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BudgetTracker tracker = new BudgetTracker();

        System.out.println("Welcome to the Personal Budget Tracker");

        while (true) {
            System.out.print("Enter initial budget: ");
            try {
                double b = Double.parseDouble(scanner.nextLine());
                if (b < 0) {
                    System.out.println("Budget cannot be negative.");
                    continue;
                }
                tracker.setTotalBudget(b);
                break;
            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }

        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1) Add Expense");
            System.out.println("2) View All Expenses");
            System.out.println("3) View Category Total");
            System.out.println("4) View Remaining Budget");
            System.out.println("5) Exit");
            System.out.print("Choose: ");
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.print("Amount: ");
                    double amt;
                    try {
                        amt = Double.parseDouble(scanner.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid amount.");
                        break;
                    }
                    System.out.print("Category: ");
                    String cat = scanner.nextLine();
                    System.out.print("Description: ");
                    String desc = scanner.nextLine();
                    tracker.addExpense(new Expense(amt, new Category(cat), desc));
                    System.out.println("Added.");
                    break;

                case "2":
                    tracker.viewExpenses();
                    break;

                case "3":
                    System.out.print("Category: ");
                    String c = scanner.nextLine();
                    System.out.println("Total: " + tracker.getCategoryTotals(new Category(c)));
                    break;

                case "4":
                    System.out.println("Remaining: " + tracker.getRemainingBudget());
                    break;

                case "5":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid.");
            }
        }

        scanner.close();
    }
}
