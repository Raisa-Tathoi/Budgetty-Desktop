package model;

// has your phone pet, can feed pet (adds 20 to health score), 
// pet has health scale that depends on (totalIncomes - totalExpenses(monthly))

public class Pet {

    public static final int MAX_HEALTH = 1000;
    public static final int MIN_HEALTH = -1000;
    public static final int FOOD = 20;
    public static final int BASE_HEALTH = 0;
    
    private int health;
    private String name;
    private int savings;
    private Incomes incomes;
    private Expenses expenses;
    private String month;
    private int lastSavings;
    
    // creates an instance of pet with given name, month, empty list of expenses and incomes at BASE_HEALTH
    // and 0 as last savings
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

    public int getHealth() {
        return health;
    }

    //REQUIRES: savings > 
    //MODIFIES: this
    //Effects: calculates health based of savings (more details on scaling to come soon)
    // (for every 100 dollars, add 100 points? for every -100 minus 100 points), health = savings
    // unless at max or min
    public void updateHealth(int s) {
        int newHealth = health + s;

        if (newHealth >= MAX_HEALTH) {
            health = MAX_HEALTH;
        } else if (newHealth <= MIN_HEALTH) {
            health = MIN_HEALTH;
        } else {
            health = newHealth;
        }

    }

    //MODIFIES: this
    //EFFECTS: adds 20 to pet health
    public void feed() {
        if (health <= (MAX_HEALTH - FOOD)) {
            health = health + FOOD;
        } else {
            health = MAX_HEALTH;
        }
    }

    // modifies: this
    // effects: calculates the balance and updatesHealth only if the newsavings is 
    // different from last savings
    public int balance() {
        int savings = incomes.totalIncomes(month) - expenses.totalExpenses(month);

        if (savings != lastSavings) {
            updateHealth(savings);
            lastSavings = savings;
        }

        return savings;        
    }
    
    //potentially want to add a feedcount that that updates when size of incomes changes

}

