package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class ExpensesTest {

    private Expense nailsTest;
    private Expense foodTest;
    private Expenses expensesTest;
    private Expense foodFebTest;
    private Expense hairTest;
    
    @BeforeEach
    public void runBefore() {

        nailsTest = new Expense(100, "May", "Nails");
        foodTest = new Expense(10, "May", "Food");
        foodFebTest = new Expense(15, "Feb", "Food");
        hairTest = new Expense(80, "Sept", "Hair");
        

        expensesTest = new Expenses();

    }

    @Test
    public void testExpenses() {

    }

    @Test
    public void testTotalMonthlyExpenses1MonthList() {

    }

    @Test
    public void testTotalMonthlyExpensesManyMonthList() {

    }

    @Test
    public void testTotal1Category1Month() {

    }

    @Test
    public void testTotal1CategoryManyMonth() {

    }

    @Test
    public void testTotalManyCategory1Month() {

    }

    @Test
    public void testTotalManyCategoryManyMonth() {

    }

}
    