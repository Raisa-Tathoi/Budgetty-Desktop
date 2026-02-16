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

    @Test
    public void testBalance() {

    }
}