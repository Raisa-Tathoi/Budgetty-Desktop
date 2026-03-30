package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// list of incomes and operations on list
public class Incomes implements Writable {

    private List<Income> incomes;

    // EFFECTS: creates an instance of Incomes with an empty arraylist
    public Incomes() {
        incomes = new ArrayList<Income>();
    }

    // MODIFIES: this
    // EFFECTS: adds an income to list of incomes
    public void add(Income income) {
        incomes.add(income);
        String description = "Income added: " + income.getMonth() + " | " + "$" + income.getAmount();
        EventLog.getInstance().logEvent(new Event(description));
    }

    public List<Income> getIncomes() {
        return incomes;
    }



    //EFFECTS: loops through list and adds up all the total income for given month if 
    //         income month equals given
    public int totalIncomes(String m) {
        int totalIncome = 0;
        for (Income i : incomes) {
            if (m.equalsIgnoreCase(i.getMonth())) {
                totalIncome = totalIncome + i.getAmount();
            
            }
        }
        return totalIncome;

    }

    // MODIFIES: json file
    // EFFECTS: writes incomes to JSON
    @Override
    public JSONObject toJson() {

        JSONObject json = new JSONObject();
        json.put("income", incomeToJson());        

                
        return json;
 
    }

    // EFFECTS: returns income in pet's incomes as a JSON array
    public JSONArray incomeToJson() {

        JSONArray jsonArray = new JSONArray();

        for (Income i : incomes) {
            jsonArray.put(i.toJson());
        }
      
        return jsonArray;
    }

}
