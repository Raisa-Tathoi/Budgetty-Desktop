package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// has your screen pet, can feed pet (adds 2 to health score), 
// pet has health scale that depends on balance, income and expenses for the month live inside pet

public class Pet implements Writable {

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 2;
    public static final int BASE_HEALTH = 0;
    public static final int HEALTH_SCALE = 10;
    
    private double health;
    private String name;
    private Incomes incomes;
    private Expenses expenses;
    private String month;
    private int lastSavings;
    
    // EFECTS: creates an instance of pet with given name, month, empty list of expenses and incomes at BASE_HEALTH
    //         and 0 as last savings
    public Pet(String name, String month) {
        incomes = new Incomes();
        expenses = new Expenses();
        health = BASE_HEALTH;
        this.month = month;
        this.name = name;
        lastSavings = 0;

    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getMonth() {
        return month;
    }

    public Incomes getIncomes() {
        return incomes;
    }

    public Expenses getExpenses() {
        return expenses;
    }

    public String getName() {
        return name;
    }

    public double getHealth() {
        return health;
    }

    // MODIFIES: this
    // Effects: calculates health based on savings, health is current savings divided by healthscale
    //          unless newHealth is at max or min, so health is only updated if -1000 <= savings <= 1000
    public void updateHealth(int s) {
        double newHealth = (s / HEALTH_SCALE);

        if (newHealth >= MAX_HEALTH) {
            health = MAX_HEALTH;
        } else if (newHealth <= MIN_HEALTH) {
            health = MIN_HEALTH;
        } else {
            health = newHealth;
        }
    }

    //MODIFIES: this
    //EFFECTS: adds food (assinged number) to pet health if it is 
    //         less than or equal to max when food added or else
    //         health = max
    public void feed() {
        if (health <= (MAX_HEALTH - FOOD)) {
            health = health + FOOD;
        } else {
            health = MAX_HEALTH;
        }
    }

    // MODIFIES: this
    // EFFECTS: calculates the balance w/ total income for pet's month - total expense
    //          and updatesHealth only if the newsavings is different from last savings
    public int balance() {
        int savings = incomes.totalIncomes(month) - expenses.totalExpenses(month);

        if (savings != lastSavings) {
            updateHealth(savings);
            lastSavings = savings;
        }

        return savings;        
    }
    
    //potentially want to add a feedcount that that updates when size of incomes changes

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("month", month);
        json.put("health", health);
        json.put("lastSavings", lastSavings);
        json.put("incomes", incomesToJson());
        json.put("incomes", expensesToJson());
        return json;
    }

    // EFFECTS: returns things in this workroom as a JSON array
    private JSONArray incomesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Income i : incomes.getIncomes()) {
            jsonArray.put(i.toJson());
        }

        return jsonArray;
    }

    // EFFECTS: returns things in this workroom as a JSON array
    private JSONArray expensesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Expense e : expenses.getExpenses()) {
            jsonArray.put(e.toJson());
        }

        return jsonArray;
    }

}

