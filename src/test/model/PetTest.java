package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PetTest {

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 20;
    
    private Pet petTest;
    private Incomes incomesTest;
    private Expenses expensesTest;
    private Expense nailsTest;
    private Expense foodTest;
    private Expense foodTest2;
    private Income income1;
    
    @BeforeEach
    void runBefore() {

        incomesTest = new Incomes();
        income1 = new Income(2000, "May");
        

        expensesTest = new Expenses();
        nailsTest = new Expense(100, "May", "Nails");
        foodTest = new Expense(10, "May", "Food");
        foodTest2 = new Expense(20, "May", "Food");

        petTest = new Pet("Bob", incomesTest, expensesTest);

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


     @Test
    public void testBalance() {

        incomesTest.add(income1);
        
        expensesTest.add(foodTest);
        expensesTest.add(foodTest2);
        expensesTest.add(nailsTest);

        assertEquals(1870, petTest.balance("May"));

    }
}