package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


@ExcludeFromJacocoGeneratedReport
public class ExpenseTest {

    private Expense expenseTest;
    
    @BeforeEach
    public void runBefore() {
        int amount = 10;
        String month = "January";
        String category = "Food";
        expenseTest = new Expense(amount, month, category);
    }

    @Test
    //effects: makes sure the right instance is created
    public void testConstructor() {
        assertEquals(10, expenseTest.getAmount());
        assertEquals("January", expenseTest.getMonth());
        assertEquals("Food", expenseTest.getCategory());

        expenseTest.setCategory("Nails");
        assertEquals("Nails", expenseTest.getCategory());

        expenseTest.setMonth("May");
        assertEquals("May", expenseTest.getMonth());

        expenseTest.setAmount(100);
        assertEquals(100, expenseTest.getAmount());

    }
}