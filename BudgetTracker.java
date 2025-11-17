
import java.util.ArrayList;
import java.util.List;

public class BudgetTracker {
    private double totalBudget;
    private double remainingBudget;
    private List<Expense> expenses;

    public BudgetTracker() {
        totalBudget = 0;
        remainingBudget = 0;
        expenses = new ArrayList<>();
    }

    public void setTotalBudget(double amount) {
        totalBudget = amount;
        recalc();
    }

    public double getRemainingBudget() {
        return remainingBudget;
    }

    public void addExpense(Expense e) {
        expenses.add(e);
        recalc();
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("None.");
            return;
        }
        for (Expense e : expenses) {
            System.out.println(e.getAmount() + " | " + e.getCategory().getName() + " | " + e.getDescription());
        }
    }

    public double getCategoryTotals(Category c) {
        double total = 0;
        for (Expense e : expenses) {
            if (e.getCategory().getName().equalsIgnoreCase(c.getName())) {
                total += e.getAmount();
            }
        }
        return total;
    }

    private void recalc() {
        double used = 0;
        for (Expense e : expenses) used += e.getAmount();
        remainingBudget = totalBudget - used;
    }
}
