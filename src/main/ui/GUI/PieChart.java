package ui.GUI;

import java.awt.*;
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

    private Pet pet;
    private String month;
    private int totalIncome;
    private int totalExpense;
    private Map<String, Integer> categoryMap;

    //effects: creates an instance of a bar graph
    public PieChart(Pet pet) {
        this.pet = pet;
        setPreferredSize(new Dimension(250, 400));
        totalExpense = pet.getExpenses().totalExpenses(pet.getMonth());
    }

    // effects: creates a hashmap of categories in list and their total amount
    public void createCategoryMap() {
        categoryMap = new HashMap<>();

        for (Expense e : pet.getExpenses().getExpenses()) {
            if (e.getMonth().equalsIgnoreCase(pet.getMonth())) {

            String category = e.getCategory();
            int amount = e.getAmount();

            categoryMap.put(category, categoryMap.getOrDefault(category, 0) + amount);

            }
        }
    }
    
}
