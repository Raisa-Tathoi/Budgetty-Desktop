package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PetTest {

    public static final int MAX_HEALTH = 1000;
    public static final int MIN_HEALTH = -1000;
    public static final int BASE_HEALTH = 0;
    public static final int FOOD = 20;
    
    private Pet petTest;
    private Expense nailsTest;
    private Expense foodTest;
    private Expense foodTest2;
    private Income income1;
    
    
    @BeforeEach
    void runBefore() {

        
        income1 = new Income(2000, "May");
        
        
        nailsTest = new Expense(100, "May", "Nails");
        foodTest = new Expense(10, "May", "Food");
        foodTest2 = new Expense(20, "May", "Food");
        

        petTest = new Pet("Bob", "May");

    }

    @Test
    public void testPetConstructor() {
        assertEquals("Bob", petTest.getName());
        assertEquals(BASE_HEALTH, petTest.getHealth());
        assertTrue(petTest.getIncomes().getIncomes().isEmpty());
        assertTrue(petTest.getExpenses().getExpenses().isEmpty());
        assertEquals("May", petTest.getMonth());
    }

    @Test
    public void setNameTest() {
        assertEquals("Bob", petTest.getName());
        petTest.setName("Maya");
        assertEquals("Maya", petTest.getName());

    }


    @Test
    public void testUpdateHealth() {

        //over max health
        assertEquals(BASE_HEALTH, petTest.getHealth());
        petTest.updateHealth(1001);
        assertEquals(MAX_HEALTH, petTest.getHealth());

        // lower than max_health
        petTest.updateHealth(-10);
        assertEquals(MAX_HEALTH - 10, petTest.getHealth());

        // exactly to max health
        petTest.updateHealth(10);
        assertEquals(MAX_HEALTH, petTest.getHealth());

        // lower than min health
        petTest.updateHealth(-2001);
        assertEquals(MIN_HEALTH, petTest.getHealth());

        // higher than min health
        petTest.updateHealth(2);
        assertEquals(MIN_HEALTH + 2, petTest.getHealth());

        // exactly at min health
        petTest.updateHealth(-2);
        assertEquals(MIN_HEALTH, petTest.getHealth());


    }

    @Test
    public void testFeed() {

        // feed at max
        assertEquals(BASE_HEALTH, petTest.getHealth());
        petTest.updateHealth(1000);
        assertEquals(MAX_HEALTH, petTest.getHealth());
        petTest.feed();
        assertEquals(MAX_HEALTH, petTest.getHealth());

        // feed at max-FOOD
        petTest.updateHealth(-FOOD);
        petTest.feed();
        assertEquals(MAX_HEALTH, petTest.getHealth());

        //feed at random point
        petTest.updateHealth(-500);
        petTest.feed();
        assertEquals((MAX_HEALTH - 500 + FOOD), petTest.getHealth());


    }


    @Test
    public void testBalance() {

        petTest.getIncomes().add(income1);
        
        petTest.getExpenses().add(foodTest);
        petTest.getExpenses().add(foodTest2);
        petTest.getExpenses().add(nailsTest);

        petTest.setMonth("May");
        assertEquals(1870, petTest.balance());

        assertEquals(MAX_HEALTH, petTest.getHealth());

        // checking pet health stays the same if savings doesnt change
        petTest.updateHealth(-500);
        assertEquals((MAX_HEALTH - 500), petTest.getHealth());
        assertEquals(1870, petTest.balance());
        assertEquals((MAX_HEALTH - 500), petTest.getHealth());



    }
}