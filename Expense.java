public class Expense {

    String description;
    double amount;
    String category;
    int month;
    boolean isNecessary;

    public Expense(String description, double amount, String category, int month, boolean isNecessary) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.month = month;
        this.isNecessary = isNecessary;
    }

    public void printExpense() {
        System.out.println("Description: " + description);
        System.out.println("Amount: " + amount);
        System.out.println("Category: " + category);
        System.out.println("Month: " + month);
        System.out.println("Is Necessary: " + isNecessary);
    }

}
