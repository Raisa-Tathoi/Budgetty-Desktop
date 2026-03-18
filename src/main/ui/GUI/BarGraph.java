package ui.GUI;

// help for this class has been taken from stackoverflow:
// https://stackoverflow.com/questions/29873878/creating-a-simple-bar-chart-in-java-reads-data-and-outputs-bar-graph

import java.awt.*;
import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Pet;

// Class Level Doc: creates the bar graph for the total income vs total expenses

@ExcludeFromJacocoGeneratedReport
public class BarGraph extends JPanel {

    private Pet pet;
    private String month;
    private int totalIncome;
    private int totalExpense;
    private int incomeHeight;
    private int expenseHeight;
    private int baseY;
    private int expenseX;
    private int incomeX;
    private int barWidth = 80;
    private int width;
    private int height;
    private int max;

    //effects: creates an instance of a bar graph
    public BarGraph(Pet pet) {
        this.pet = pet;
        setPreferredSize(new Dimension(250, 400));
    }

    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);

        width = getWidth();
        height = getHeight();
        baseY = height - 50;

        month = pet.getMonth();
        totalIncome = pet.getIncomes().totalIncomes(month);
        totalExpense = pet.getExpenses().totalExpenses(month);

        max = Math.max(totalIncome, totalExpense);

        if (max == 0) {
            return;
        }

        incomeGraph(g);
        expenseGraph(g);
    }

    // effects: builds income bar
    public void incomeGraph(final Graphics g) {
        incomeHeight = (int) ((double) totalIncome / max * (height - 100));
        incomeX = width / 3;

        g.setColor(Color.getHSBColor(1.58f, 0.98f, 0.196f));
        g.fillRect(incomeX, baseY - incomeHeight, barWidth, incomeHeight);
        g.drawString("Income", incomeX + 10, baseY + 15);
        g.drawString("$" + totalIncome, incomeX + 10, baseY - incomeHeight - 5);

    }

    public void expenseGraph(final Graphics g) {
        expenseHeight = (int) ((double) totalExpense / max * (height - 100));
        expenseX = 2 * width / 3;

        g.setColor(Color.getHSBColor(3.38f, 0.98f, 0.196f));
        g.fillRect(expenseX, baseY - expenseHeight, barWidth, expenseHeight);
        g.drawString("Expense", expenseX + 5, baseY + 15);
        g.drawString("$" + totalExpense, expenseX + 5, baseY - expenseHeight - 5);
    }
}

