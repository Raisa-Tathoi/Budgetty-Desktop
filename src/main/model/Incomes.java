package model;

import java.util.ArrayList;
import java.util.List;

// list of incomes and operations on list
public class Incomes {

    private List<Income> incomes;

    public Incomes() {
        incomes = new ArrayList<Income>();
    }

    public void add(Income income) {
        incomes.add(income);
    }


    //REQUIRES: month to be a valid month
    //EFFECTS: loops through list and adds up all the total income for given month if income month equals given
    public int totalIncomes(String month) {
        return -1; //stub
    }

}
