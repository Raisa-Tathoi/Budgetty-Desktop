package ui.GUI;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.*;

// use JavaFX; oracle might be of help: 
// https://docs.oracle.com/javase/8/javafx/user-interface-tutorial/pie-chart.htm#:~:text=Creating%20a%20Pie%20Chart,creates%20the%20basic%20pie%20chart.&text=The%20result%20of%20compiling%20and,shown%20in%20Figure%2031%2D2.&text=In%20addition%20to%20the%20basic,by%20calling%20the%20setTitle%20method.

// creates the pie chart for expenses and categories

@ExcludeFromJacocoGeneratedReport
public class PieChart extends JPanel {

    private String month;
    private int totalIncome;
    private int totalExpense;
    private Map<String, Integer> categoryMap;
    private static final Color[] COLOURS = {
            new Color(255, 99, 132),
            new Color(54, 162, 235),
            new Color(255, 206, 86),
            new Color(75, 192, 192),
            new Color(153, 102, 255),
            new Color(255, 159, 64),
            new Color(99, 255, 132)
    };
    private final ArrayList<String> categories;
    private Graphics2D g2;
    private int diameter;
    private int x;
    private int y;

    // effects: creates an instance of a bar graph
    public PieChart(Map<String, Integer> categoryMap, int totalExpense) {
        setPreferredSize(new Dimension(250, 400));
        this.categoryMap = categoryMap;
        this.totalExpense = totalExpense;
        this.categories = new ArrayList<>(categoryMap.keySet());
    }

    /*
     * // effects: creates a hashmap of categories in list and their total amount
     * public void createCategoryMap() {
     * categoryMap = new HashMap<>();
     * 
     * for (Expense e : pet.getExpenses().getExpenses()) {
     * if (e.getMonth().equalsIgnoreCase(pet.getMonth())) {
     * 
     * String category = e.getCategory();
     * int amount = e.getAmount();
     * 
     * categoryMap.put(category, categoryMap.getOrDefault(category, 0) + amount);
     * 
     * }
     * }
     * }
     * 
     * private int total() {
     * totalExpense = 0;
     * for (int value : categoryMap.values()) {
     * totalExpense += value;
     * }
     * 
     * return totalExpense;
     * 
     * }
     */

    @Override
    protected void paintComponent(final Graphics g) {

        super.paintComponent(g);

        g2 = (Graphics2D) g;
        // createCategoryMap();
        // totalExpense = total();

        if (totalExpense == 0 || categories.isEmpty()) {
            g.drawString("No expenses to display.", 20, 20);
            return;
        }

        buildChart();
        buildLegend();

    }

    public void buildChart() {
        diameter = Math.min(getWidth(), getHeight() - 120) - 40;
        x = (getWidth() - diameter) / 2;
        y = 20;

        int startAngle = 0;
        for (int i = 0; i < categories.size(); i++) {
            String category = categories.get(i);
            int value = categoryMap.get(category);

            // last slice fills any rounding gap
            int arcAngle = (i == categories.size() - 1)
                    ? 360 - startAngle
                    : (int) Math.round(360.0 * value / totalExpense);

            g2.setColor(COLOURS[i % COLOURS.length]);
            g2.fillArc(x, y, diameter, diameter, startAngle, arcAngle);

            // thin white border between slices
            g2.setColor(Color.WHITE);
            g2.drawArc(x, y, diameter, diameter, startAngle, arcAngle);

            startAngle += arcAngle;
        }
    }

    public void buildLegend() {
        int legendY = y + diameter + 20;
        int legendX = 20;
        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));

        for (int i = 0; i < categories.size(); i++) {
            String category = categories.get(i);
            int value = categoryMap.get(category);
            int pct = (int) Math.round(100.0 * value / totalExpense);

            g2.setColor(COLOURS[i % COLOURS.length]);
            g2.fillRect(legendX, legendY - 12, 14, 14);

            g2.setColor(Color.BLACK);
            g2.drawString(category + ": $" + value + " (" + pct + "%)", legendX + 20, legendY);
            legendY += 20;
        }
    }

    public void update(Map<String, Integer> categoryMap, int totalExpense) {
        this.categoryMap = categoryMap;
        this.totalExpense = totalExpense;
        this.categories.clear();
        this.categories.addAll(categoryMap.keySet());
    }
}
