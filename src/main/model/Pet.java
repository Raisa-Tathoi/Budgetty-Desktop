package model;

// has your phone pet, can feed pet (adds 20 to health score), 
// pet has health scale that depends on (totalIncomes - totalExpenses(monthly))

public class Pet {

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 20;
    
    private int health;
    private String name;
    private int savings;
    private Incomes incomes;
    private Expenses expenses;
    
    // creates an instance of pet with given name and at max health, incomes and expenses
    public Pet(String name, Incomes incomes, Expenses expenses) {
        this.incomes = incomes;
        this.expenses = expenses;
        this.name = name;
        health = MAX_HEALTH;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setName(String name) {
        this.name = name;
    }

    //REQUIRES: savings > 
    //MODIFIES: this
    //Effects: calculates health based of savings (more details on scaling to come soon)
    // (for every 100 dollars, add 10 points? for every -100 minus 10 points?)
    public void updateHealth() {
        //stub
    }

    //REQUIRES: health < MAX_HEALTH - 20
    //MODIFIES: this
    //EFFECTS: adds 20 to pet health
    public void feed() {
        //stub
    }

    //effects: calculates the savings for a month
    public int balance(String month) {
        savings = incomes.totalIncomes(month) - expenses.totalExpenses(month);
        return savings;
    }
    
    //potentially want to add a feedcount that that updates when size of incomes changes

}

