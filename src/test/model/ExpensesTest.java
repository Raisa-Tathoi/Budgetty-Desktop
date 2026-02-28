package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class ExpensesTest {

    private Expense nailsTest;
    private Expense foodTest;
    private Expenses expensesTest;
    private Expense foodFebTest;
    private Expense hairTest;
    private Expense foodTest2;
    
    @BeforeEach
    public void runBefore() {

        nailsTest = new Expense(100, "May", "Nails");
        foodTest = new Expense(10, "May", "Food");
        foodTest2 = new Expense(20, "May", "Food");
        foodFebTest = new Expense(15, "Feb", "Food");
        hairTest = new Expense(80, "Sept", "Hair");
        

        expensesTest = new Expenses();

    }

    @Test
    // tests to see if creates empty list
    public void testExpenses() {
        assertTrue(expensesTest.getExpenses().isEmpty());
    }

    @Test
    public void testTotalMonthlyExpenses1MonthList() {
        expensesTest.add(nailsTest);
        assertEquals(100, expensesTest.totalExpenses("May"));

        expensesTest.add(foodTest);
        assertEquals(110, expensesTest.totalExpenses("May"));
    }

    @Test
    public void testTotalMonthlyExpensesManyMonthList() {
        expensesTest.add(nailsTest);
        expensesTest.add(foodTest);
        assertEquals(110, expensesTest.totalExpenses("May"));

        expensesTest.add(foodFebTest);
        assertEquals(110, expensesTest.totalExpenses("May"));
        assertEquals(15, expensesTest.totalExpenses("Feb"));


    }

    @Test
    public void testTotal1Category1Month() {
        expensesTest.add(foodTest);
        assertEquals(10, expensesTest.totalExpenses("May", "Food"));

        expensesTest.add(foodTest2);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));


    }

    @Test
    public void testTotal1CategoryManyMonth() {

        expensesTest.add(foodTest);
        assertEquals(10, expensesTest.totalExpenses("May", "Food"));

        expensesTest.add(foodTest2);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));

        expensesTest.add(foodFebTest);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));
        assertEquals(15, expensesTest.totalExpenses("Feb", "Food"));

    }

    @Test
    public void testTotalManyCategory1Month() {

        expensesTest.add(foodTest);
        expensesTest.add(foodTest2);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));
        
        expensesTest.add(nailsTest);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));
        assertEquals(100, expensesTest.totalExpenses("May", "Nails"));

    }

    @Test
    public void testTotalManyCategoryManyMonth() {

        expensesTest.add(foodTest);
        expensesTest.add(foodTest2);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));

        expensesTest.add(nailsTest);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));
        assertEquals(100, expensesTest.totalExpenses("May", "Nails"));

        expensesTest.add(foodFebTest);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));
        assertEquals(15, expensesTest.totalExpenses("Feb", "Food"));

        expensesTest.add(hairTest);
        assertEquals(30, expensesTest.totalExpenses("May", "Food"));
        assertEquals(80, expensesTest.totalExpenses("Sept", "Hair"));



    }


}
    