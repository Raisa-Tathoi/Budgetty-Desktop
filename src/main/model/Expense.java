package model;

// has expense, with amount, month and category

public class Expense {

    private int amount;
    private String month;
    private String category;

    //EFFECTS: creates an instance of expense with given amount, month and category
    public Expense(int amount, String month, String category) {
        this.amount = amount;
        this.month = month;
        this.category = category;
    }

    public int getAmount() {
        return amount;
    }

    public String getMonth() {
        return month;
    }

    public String getCategory() {
        return category;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setCategory(String category) {
        this.category = category;
    }

}