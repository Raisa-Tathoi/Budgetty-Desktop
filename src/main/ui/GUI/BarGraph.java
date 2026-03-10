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

    //effects: creates an instance of a bar graph
    public BarGraph(Pet pet) {
        this.pet = pet;
        setPreferredSize(new Dimension(250, 400));
    }

    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        int barWidth = 80;
        
        month = pet.getMonth();
        totalIncome = pet.getIncomes().totalIncomes(month);
        totalExpense = pet.getExpenses().totalExpenses(month);

        int max = Math.max(totalIncome, totalExpense);

        if (max == 0) {
            return;
        }

        int incomeHeight = (int) ((double) totalIncome / max * (height - 100));
        int expenseHeight = (int) ((double) totalExpense / max * (height - 100));

        int incomeX = width / 3;
        int expenseX = 2 * width / 3;

        int baseY = height - 50;

        // Income bar
        g.setColor(Color.GREEN);
        g.fillRect(incomeX, baseY - incomeHeight, barWidth, incomeHeight);

        // Expense bar
        g.setColor(Color.RED);
        g.fillRect(expenseX, baseY - expenseHeight, barWidth, expenseHeight);

        g.setColor(Color.BLACK);

        g.drawString("Income", incomeX + 10, baseY + 15);
        g.drawString("Expense", expenseX + 5, baseY + 15);

        g.drawString("$" + totalIncome, incomeX + 10, baseY - incomeHeight - 5);
        g.drawString("$" + totalExpense, expenseX + 5, baseY - expenseHeight - 5);
    }
}

