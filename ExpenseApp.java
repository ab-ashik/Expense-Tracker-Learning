

public class ExpenseApp {

    public static void main(String[] args) {
        Expense expense_1 = new Expense("Uber to office", 350.0, "Transport", 1, true   );
        expense_1 = new Expense("Uber to office", 350.0, "Transport", 1, true);
        expense_1.printExpense();

        Expense expense_2 = new Expense("Dinner with friends", 100.0, "Food", 1, true);
        expense_2.printExpense();
    
    }

}
