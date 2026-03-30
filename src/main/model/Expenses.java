package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// list of expenses and operations on list

public class Expenses implements Writable {

    private List<Expense> expenses;

    // EFFECTS: creates an instance of Expenses with an empty array list
    public Expenses() {
        expenses = new ArrayList<Expense>();
    }

    // MODIFIES: this
    // EFFECTS: adds an expense to list of expenses
    public void add(Expense expense) {
        expenses.add(expense);
        String description = "Expense added: " + expense.getMonth() + " | " + "$" + expense.getAmount();
        EventLog.getInstance().logEvent(new Event(description));
    }

    public List<Expense> getExpenses() {
        return expenses;
    }


    //REQUIRES: month to be a valid month
    //EFFECTS: loops through list and adds up all the total expense for given month if month equals given
    public int totalExpenses(String month) {
        int totalExpense = 0;
        for (Expense e : expenses) {
            if (month.equalsIgnoreCase(e.getMonth())) {
                totalExpense = totalExpense + e.getAmount();
            
            }
        } 
        return totalExpense;
        
    }

    //REQUIRES: month to be a valid month, category to be a string with <= 1 char
    //EFFECTS: loops through list and adds up all the total expense for given month 
    //         if month and category equal given
    public int totalExpenses(String month, String category) {
        int totalExpense = 0;
        for (Expense e : expenses) {
            if (month.equals(e.getMonth())) {
                if (category.equals(e.getCategory())) {
                    totalExpense = totalExpense + e.getAmount();
                }                
            }
        }
        
        return totalExpense;
    }

    // MODIFIES: json file
    // EFFECTS: writes expenses to JSON
    @Override
    public JSONObject toJson() {

        JSONObject json = new JSONObject();
        json.put("expense", expenseToJson());        

                
        return json;
 
    }

    // EFFECTS: returns expense in pet's expenses as a JSON array
    public JSONArray expenseToJson() {

        JSONArray jsonArray = new JSONArray();

        for (Expense e : expenses) {
            jsonArray.put(e.toJson());
        }
      
        return jsonArray;
    }

}