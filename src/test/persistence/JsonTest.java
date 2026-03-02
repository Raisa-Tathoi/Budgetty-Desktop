package persistence;

import model.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkIncome(int amount, String month, Income income) {
        assertEquals(amount, income.getAmount());
        assertEquals(month, income.getMonth());
        assertEquals(month + ": " + amount, income.toString());
    }

    protected void checkExpense(int amount, String month, String category, Expense expense) {
        assertEquals(amount, expense.getAmount());
        assertEquals(month, expense.getMonth());
        assertEquals(category, expense.getCategory());
        assertEquals(month + ": " + category + " | " + amount, expense.toString());
    }
}
