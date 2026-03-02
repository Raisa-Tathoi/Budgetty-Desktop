package persistence;

import model.*;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
class JsonWriterTest extends JsonTest {
    //NOTE TO CPSC 210 STUDENTS: the strategy in designing tests for the JsonWriter is to
    //write data to a file and then use the reader to read it back in and check that we
    //read in a copy of what was written out.

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 2;
    public static final int BASE_HEALTH = 0;
    public static final int HEALTH_SCALE = 10;

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyWorkroom() {
        try {
            Pet p = new Pet("","");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyPet.json");
            writer.open();
            writer.write(p);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyPet.json");
            p = reader.read();
            assertTrue(p.getName().isEmpty());
            assertEquals(BASE_HEALTH, p.getHealth());
            assertTrue(p.getIncomes().getIncomes().isEmpty());
            assertTrue(p.getExpenses().getExpenses().isEmpty());
            assertTrue(p.getMonth().isEmpty());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWorkroom() {
        try {
            Pet p = new Pet("Bob", "May");

            Income income = new Income(2000, "May");
            Expense expense = new Expense(10, "May", "Food");

            p.getIncomes().add(income);
            p.getExpenses().add(expense);
            
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralPet.json");
            writer.open();
            writer.write(p);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralPet.json");
            p = reader.read();
            assertEquals("Bob", p.getName());
            assertEquals("May", p.getMonth());
            Incomes incomes = p.getIncomes();
            assertEquals(1, incomes.getIncomes().size());
            checkIncome(2000, "May", incomes.getIncomes().get(0));
            Expenses expenses = p.getExpenses();
            assertEquals(1, expenses.getExpenses().size());
            checkExpense(10, "May", "Food", expenses.getExpenses().get(0));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
} 