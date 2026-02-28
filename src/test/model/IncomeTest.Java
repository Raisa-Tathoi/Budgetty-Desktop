package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;


@ExcludeFromJacocoGeneratedReport
public class IncomeTest {
    
    private Income testIncome; 

    @BeforeEach
    public void runBefore() {
        
        testIncome = new Income(1000, "May");

    }

    @Test
    public void testIncomeConstructor() {
        assertEquals(1000, testIncome.getAmount());
        assertEquals("May", testIncome.getMonth());

        testIncome.setAmount(2000);
        assertEquals(2000, testIncome.getAmount());

        testIncome.setMonth("Feb");
        assertEquals("Feb", testIncome.getMonth());

    }
}