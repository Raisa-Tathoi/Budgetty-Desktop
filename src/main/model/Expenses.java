package model;

import java.util.ArrayList;
import java.util.List;

// list of expenses and operations on list
public class Expenses {

    private List<Expense> expenses;

    public Expenses() {
        expenses = new ArrayList<>();
    }

    //REQUIRES: month to be a valid month
    //EFFECTS: loops through list and adds up all the total expense for given month if income month equals given
    public int totalExpenses(String month) {
        return -1; //stub
    }

    //REQUIRES: month to be a valid month, category to be a string with <= 1 char
    //EFFECTS: loops through list and adds up all the total expense for given month 
    //         if income month equals given and category
    public int totalExpenses(String month, String category) {
        return -1; //stub
    }



}