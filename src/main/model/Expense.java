package model;

import org.json.JSONObject;
import persistence.Writable;

// Expense with amount, month and category

public class Expense implements Writable {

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

    // MODIFIES: json file
    // EFFECTS: writes expense to JSON
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        
        json.put("amount", amount);
        json.put("month", month);
        json.put("category", category);
        return json;
    }

    // EFFECTS: strings month, category and ammount together
    @Override
    public String toString() {
        return month + ": " + category + " | " + amount;
    }

}