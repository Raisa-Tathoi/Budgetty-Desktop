 package model;

import org.json.JSONObject;
import persistence.Writable;

// has income, with amount and month

public class Income implements Writable {

    private int amount;
    private String month;

    //EFFECTS: creates an instance of income with given amount & month
    public Income(int amount, String month) {
        this.amount = amount;
        this.month = month;
    }

    public int getAmount() {
        return amount;
    }

    public String getMonth() {
        return month;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    // MODIFIES: json file
    // EFFECTS: writes income to JSON
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        
        json.put("amount", amount);
        json.put("month", month);
        return json;
    }

    // EFFECTS: strings month and amount together
    @Override
    public String toString() {
        return month + ": " + amount;
    }

}
