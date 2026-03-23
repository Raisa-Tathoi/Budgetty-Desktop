package ui.GUI;

// help for this class has been taken from stackoverflow:
// https://stackoverflow.com/questions/29873878/creating-a-simple-bar-chart-in-java-reads-data-and-outputs-bar-graph

import java.awt.*;
import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Pet;

/*
 * Represents a bar graph comparing total income vs total expenses for the pet's month
 */
@ExcludeFromJacocoGeneratedReport
public class BarGraph extends JPanel {

    private Pet pet;
    private static final int BAR_WIDTH = 80;

    // EFFECTS: creates an instance of a bar graph for the given pet
    public BarGraph(Pet pet) {
        this.pet = pet;
        setPreferredSize(new Dimension(250, 400));
    }

    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);

        String month = pet.getMonth();
        int totalIncome = pet.getIncomes().totalIncomes(month);
        int totalExpense = pet.getExpenses().totalExpenses(month);
        int max = Math.max(totalIncome, totalExpense);

        if (max == 0) {
            return;
        }

        int width = getWidth();
        int height = getHeight();
        int baseY = height - 50;

        incomeBar(g, width, height, baseY, totalIncome, max);
        expenseBar(g, width, height, baseY, totalExpense, max);
    }

    // EFFECTS: draws the income bar with label and amount
    public void incomeBar(Graphics g, int width, int height, int baseY, int totalIncome, int max) {
        int incomeHeight = (int) ((double) totalIncome / max * (height - 100));
        int incomeX = width / 3;

        g.setColor(Color.getHSBColor(1.58f, 0.98f, 0.196f));
        g.fillRect(incomeX, baseY - incomeHeight, BAR_WIDTH, incomeHeight);
        g.drawString("Income", incomeX + 10, baseY + 15);
        g.drawString("$" + totalIncome, incomeX + 10, baseY - incomeHeight - 5);

    }

    // EFFECTS: draws the expense bar with label and amount
    public void expenseBar(Graphics g, int width, int height, int baseY, int totalExpense, int max) {
        int expenseHeight = (int) ((double) totalExpense / max * (height - 100));
        int expenseX = 2 * width / 3;

        g.setColor(Color.getHSBColor(3.38f, 0.98f, 0.196f));
        g.fillRect(expenseX, baseY - expenseHeight, BAR_WIDTH, expenseHeight);
        g.drawString("Expense", expenseX + 5, baseY + 15);
        g.drawString("$" + totalExpense, expenseX + 5, baseY - expenseHeight - 5);
    }
}

