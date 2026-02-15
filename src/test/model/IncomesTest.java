package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class IncomesTest {

    private Income febIncome;
    private Income mayIncome;
    private Incomes incomesTest;



    @BeforeEach
    public void runBefore() {

        febIncome = new Income(1000, "Feb");
        mayIncome = new Income(2000, "May");

        incomesTest = new Incomes();

    }

    @Test
    public void testIncomesConstructor() {

    }

    @Test
    public void totalIncomes1Month() {

    }

    @Test
    public void totalIncomesManyMonth() {

    }
}
