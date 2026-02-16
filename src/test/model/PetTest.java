package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PetTest {

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 20;
    
    private Pet petTest;
    
    @BeforeEach
    void runBefore() {

        petTest = new Pet("Bob");

    }

    @Test
    public void testPetConstructor() {
        assertEquals("Bob", petTest.getName());
        assertEquals(MAX_HEALTH, petTest.getHealth());
    }

    @Test
    public void testUpdateHealth() {

    }

    @Test
    public void testFeed() {

    }


 /*    @Test
    public void testBalance() {
        Incomes i = new Incomes();
        Income income1 = new Income(2000, "May");
        i.add(income1);

        nailsTest = new Expense(100, "May", "Nails");
        foodTest = new Expense(10, "May", "Food");
        foodTest2 = new Expense(20, "May", "Food");
        foodFebTest = new Expense(15, "Feb", "Food");
        hairTest = new Expense(80, "Sept", "Hair");
        

        expensesTest = new Expenses();
        
        expensesTest.add(foodTest);
        expensesTest.add(foodTest2);
        expensesTest.add(nailsTest);

        assertEquals(130, b.balance("May"));

    } */
}