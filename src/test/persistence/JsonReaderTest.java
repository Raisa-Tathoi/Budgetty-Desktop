package persistence;

import model.*;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
class JsonReaderTest extends JsonTest {

    public static final int MAX_HEALTH = 100;
    public static final int MIN_HEALTH = -100;
    public static final int FOOD = 2;
    public static final int BASE_HEALTH = 0;
    public static final int HEALTH_SCALE = 10;

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Pet p = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyPet() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyPet.json");
        try {
            Pet p = reader.read();
            assertTrue(p.getName().isEmpty());
            assertEquals(BASE_HEALTH, p.getHealth());
            assertTrue(p.getIncomes().getIncomes().isEmpty());
            assertTrue(p.getExpenses().getExpenses().isEmpty());
            assertTrue(p.getMonth().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralPet() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralPet.json");
        try {
            Pet p = reader.read();
            assertEquals("Bob", p.getName());
            assertEquals("May", p.getMonth());
            Incomes incomes = p.getIncomes();
            assertEquals(2, incomes.getIncomes().size());
            checkIncome(200, "May", incomes.getIncomes().get(0));
            checkIncome(300, "May", incomes.getIncomes().get(1));
            Expenses expenses = p.getExpenses();
            assertEquals(2, expenses.getExpenses().size());
            checkExpense(10, "May", "Food", expenses.getExpenses().get(0));
            checkExpense(30, "May", "Grocery", expenses.getExpenses().get(1));
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}