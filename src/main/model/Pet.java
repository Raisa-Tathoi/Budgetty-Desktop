package model;

// has your phone pet, can feed pet (adds 20 to health score), pet has health scale that depends on savings

public class Pet {

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 20;
    
    private int health;
    private String name;
    
    // creates an instance of pet with given name and at max health
    public Pet(String name) {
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

    //MODIFIES: this
    //Effects: calculates health based of savings (more details on scaling to come soon)
    public void updateHealth() {
        //stub
    }

    //MODIFIES: this
    //EFFECTS: adds 20 to pet health
    public void feed() {
        //stub
    }
}
