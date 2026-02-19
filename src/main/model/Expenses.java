package model;

import java.util.ArrayList;
import java.util.List;

// list of expenses and operations on list
public class Expenses {

    private List<Expense> expenses;
    private Expense expense;
    private int savings;
    private Incomes incomes;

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
    public int totalExpenses(String m) {
        int totalExpense = 0;
        for (Expense e : expenses) {
            if (m.equalsIgnoreCase(e.getMonth())) {
                totalExpense = totalExpense + e.getAmount();
            
            }
        } 
        return totalExpense;
    }

    //REQUIRES: month to be a valid month, category to be a string with <= 1 char
    //EFFECTS: loops through list and adds up all the total expense for given month 
    //         if income month equals given and category
    public int totalExpenses(String m, String c) {
        int totalExpense = 0;
        for (Expense e : expenses) {
            if (m == e.getMonth()) {
                if (c == e.getCategory()) {
                    totalExpense = totalExpense + e.getAmount();
                }                
            }
        } 
        return totalExpense;
    }

    

}