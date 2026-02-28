package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


@ExcludeFromJacocoGeneratedReport
public class PetTest {

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 2;
    public static final int BASE_HEALTH = 0;
    public static final int HEALTH_SCALE = 10;
    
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
        petTest.updateHealth((MAX_HEALTH * HEALTH_SCALE) + 1);
        assertEquals(MAX_HEALTH, petTest.getHealth());

        // lower than max_health
        petTest.updateHealth((MAX_HEALTH * HEALTH_SCALE) - 1);
        assertEquals((((MAX_HEALTH * HEALTH_SCALE) - 1) / HEALTH_SCALE), petTest.getHealth());

        // exactly to max health
        petTest.updateHealth((MAX_HEALTH * HEALTH_SCALE));
        assertEquals(MAX_HEALTH, petTest.getHealth());

        // lower than min health
        petTest.updateHealth((MIN_HEALTH * HEALTH_SCALE) - 1);
        assertEquals(MIN_HEALTH, petTest.getHealth());

        // higher than min health
        petTest.updateHealth((MIN_HEALTH * HEALTH_SCALE) + 1);
        assertEquals(MIN_HEALTH + 1, petTest.getHealth());

        // exactly at min health
        petTest.updateHealth(MIN_HEALTH * HEALTH_SCALE);
        assertEquals(MIN_HEALTH, petTest.getHealth());


    }

    @Test
    public void testFeed() {

        // feed at max
        assertEquals(BASE_HEALTH, petTest.getHealth());
        petTest.updateHealth(MAX_HEALTH * HEALTH_SCALE);
        assertEquals(MAX_HEALTH, petTest.getHealth());
        petTest.feed();
        assertEquals(MAX_HEALTH, petTest.getHealth());

        // feed at max-FOOD
        petTest.updateHealth((MAX_HEALTH * HEALTH_SCALE) - FOOD);
        petTest.feed();
        assertEquals(MAX_HEALTH, petTest.getHealth());

        //feed at random point
        petTest.updateHealth((MAX_HEALTH * HEALTH_SCALE) - 500);
        petTest.feed();
        assertEquals(((((MAX_HEALTH * HEALTH_SCALE) - 500) / HEALTH_SCALE) + FOOD), petTest.getHealth());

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
        petTest.updateHealth((MAX_HEALTH * HEALTH_SCALE) - 500);
        assertEquals((((MAX_HEALTH * HEALTH_SCALE) - 500) / HEALTH_SCALE), petTest.getHealth());
        assertEquals(1870, petTest.balance());
        assertEquals((((MAX_HEALTH * HEALTH_SCALE) - 500) / HEALTH_SCALE), petTest.getHealth());

    }
}