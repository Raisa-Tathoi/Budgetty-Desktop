package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


@ExcludeFromJacocoGeneratedReport
public class IncomesTest {

    private Income mayIncome1;
    private Incomes incomesTest;
    private Income febIncome2;
    private Income febIncome1;




    @BeforeEach
    public void runBefore() {

        febIncome1 = new Income(1000, "Feb");
        febIncome2 = new Income(500, "Feb");
        mayIncome1 = new Income(2000, "May");


        incomesTest = new Incomes();

    }

    @Test
    public void testIncomesConstructor() {

        assertTrue(incomesTest.getIncomes().isEmpty());

    }

    @Test
    public void totalIncomes1Month() {
        incomesTest.add(febIncome1);
        assertEquals(1000, incomesTest.totalIncomes("Feb"));

        incomesTest.add(febIncome2);
        assertEquals(1500, incomesTest.totalIncomes("Feb"));

        

    }

    @Test
    public void totalIncomesManyMonth() {

        incomesTest.add(febIncome1);
        incomesTest.add(febIncome2);
        incomesTest.add(mayIncome1);

        assertEquals(2000, incomesTest.totalIncomes("May"));

        assertEquals(1500, incomesTest.totalIncomes("Feb"));



    }
}
