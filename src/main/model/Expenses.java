package model;

import java.util.ArrayList;
import java.util.List;

// list of expenses and operations on list
public class Expenses {

    private List<Expense> expenses;


    // creates an empty array list
    public Expenses() {
        expenses = new ArrayList<Expense>();
    }

    public void add(Expense expense) {
        expenses.add(expense);
    }

    public List<Expense> getExpenses() {
        return expenses;
    }


    //REQUIRES: month to be a valid month
    //EFFECTS: loops through list and adds up all the total expense for given month if income month equals given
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
    //         if income month equals given and category
    public int totalExpenses(String month, String category) {
        int totalExpense = 0;
        for (Expense e : expenses) {
            if (month == e.getMonth()) {
                if (category == e.getCategory()) {
                    totalExpense = totalExpense + e.getAmount();
                }                
            }
        } 
        return totalExpense;
    }

    

}