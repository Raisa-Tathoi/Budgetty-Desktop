package model;

import java.util.ArrayList;
import java.util.List;

// list of incomes and operations on list
public class Incomes {

    private List<Income> incomes;

    // creates an instance of Incomes with an empty arraylist
    public Incomes() {
        incomes = new ArrayList<Income>();
    }

    public void add(Income income) {
        incomes.add(income);
    }

    public List<Income> getIncomes() {
        return incomes;
    }


    //REQUIRES: month to be a valid month
    //EFFECTS: loops through list and adds up all the total income for given month if 
    // income month equals given
    public int totalIncomes(String m) {
        int totalIncome = 0;
        for (Income i : incomes) {
            if (m.equalsIgnoreCase(i.getMonth())) {
                totalIncome = totalIncome + i.getAmount();
            
            }
        } 
        return totalIncome;

    }

}
