package ui.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.*;

/*
 * Represents the Expense window for viewing, adding, and filtering expense entries
 */
@ExcludeFromJacocoGeneratedReport
public class ExpenseFrame extends JFrame implements ActionListener {

    private JPanel viewExpensePanel;
    private JPanel pieChartPanel;
    private Pet pet;
    private JButton addExpenseButton;
    private JTable expenseTable;
    private JLabel totalExpenseLabel;
    private JComboBox<String> monthFilter;
    private JPanel topPanel;
    private TableRowSorter<DefaultTableModel> sorter;

    private JComboBox<String> categoryFilter;
    private PieChart pieChart;
    private int totalExpense;
    private Map<String, Integer> categoryMap;

    private Runnable onUpdate;

    // EFFECTS: sets up Expense window positioned at bottom left of screen
    public ExpenseFrame(Pet pet, Runnable onUpdate) {
        this.pet = pet;
        this.onUpdate = onUpdate;
        setTitle("Expense");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        setLayout(new GridLayout(1, 2, 10, 0));

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(0, screenSize.height - getHeight());

        viewExpensePanel();
        updateData();
        pieChartPanel();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: constructs expense view panel with table, filters, and total label
    public void viewExpensePanel() {
        viewExpensePanel = new JPanel();
        viewExpensePanel.setBackground(Color.pink);
        viewExpensePanel.setLayout(new BorderLayout());
        add(viewExpensePanel);
        addTopPanel();
        viewAllExpense();
        totalExpenseLabel();
        refreshExpense();

    }

    // MODIFIES: this
    // EFFECTS: constructs top panel with add button, month filter, and category filter
    public void addTopPanel() {
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        addExpenseButton();
        createMonthFilter();
        createCategoryFilter();
        viewExpensePanel.add(topPanel, BorderLayout.NORTH);
    }

    // MODIFIES: this
    // EFFECTS: adds a category filter dropdown to the top panel
    public void createCategoryFilter() {
        String[] categories = { "All", "Food", "Transport", "Entertainment", "Bills", "Shopping", "Household",
                "Miscellaneous" };
        categoryFilter = new JComboBox<>(categories);

        categoryFilter.addActionListener(e -> filterCategory());

        topPanel.add(new JLabel("Category:"));
        topPanel.add(categoryFilter);
    }

    // MODIFIES: this
    // EFFECTS: filters expense table by selected category; shows all if "All" is selected
    public void filterCategory() {

        String selectedCat = (String) categoryFilter.getSelectedItem();

        if (selectedCat.equalsIgnoreCase("All")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter(selectedCat, 2));
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a month filter dropdown to the top panel
    public void createMonthFilter() {
        String[] months = {
                "All", "Jan", "Feb", "Mar", "Apr",
                "May", "Jun", "Jul", "Aug",
                "Sep", "Oct", "Nov", "Dec"
        };

        monthFilter = new JComboBox<>(months);

        monthFilter.addActionListener(e -> filterTable());

        topPanel.add(new JLabel("Month:"));
        topPanel.add(monthFilter);
    }

    // MODIFIES: this
    // EFFECTS: filters expense table by selected month; shows all if "All" is selected
    public void filterTable() {
        String selectedMonth = (String) monthFilter.getSelectedItem();

        if (selectedMonth.equalsIgnoreCase("All")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)^" + selectedMonth, 0));
        }
    }

    // MODIFIES: this
    // EFFECTS: adds an Add Expense button to the top panel
    public void addExpenseButton() {
        addExpenseButton = new JButton("Add Expense");
        addExpenseButton.addActionListener(e -> addExpense());
        topPanel.add(addExpenseButton);

    }

    // MODIFIES: this
    // EFFECTS: prompts user for expense amount, month, and category, adds expense to pet,
    //          refreshes table, total label, pie chart, and balance
    public void addExpense() {
        String amountStr = JOptionPane.showInputDialog("Enter Expense amount:");
        int amount = Integer.parseInt(amountStr);

        String month = JOptionPane.showInputDialog("Enter month:");
        String lowerMonth = month.toLowerCase();
        String formattedMonth = lowerMonth.substring(0, 1).toUpperCase() + lowerMonth.substring(1);

        String category = selectCategory();
        Expense expense = new Expense(amount, formattedMonth, category);
        pet.getExpenses().add(expense);

        refreshExpense();
        updateTotalExpense();
        updateData();
        pieChart.repaint();
        onUpdate.run();

        JOptionPane.showMessageDialog(this, "Expense added!");
    }

    // MODIFIES: this
    // EFFECTS: rebuilds category map and total, then updates pie chart if initialized
    public void updateData() {
        createCategoryMap();
        totalExpense = total();
        if (pieChart != null) {
            pieChart.update(categoryMap, totalExpense);
            pieChart.repaint();
        }
    }

    // MODIFIES: this
    // EFFECTS: builds a map of category to total amount for the pet's month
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

    // EFFECTS: returns sum of all values in categoryMap
    private int total() {
        int sum = 0;
        for (int value : categoryMap.values()) {
            sum += value;
        }
        return sum;
    }

    // EFFECTS: opens a dropdown dialog for category selection and returns selected category
    public String selectCategory() {
        String[] categories = { "Food", "Transport", "Entertainment", "Bills", "Shopping", "Household",
                "Miscellaneous" };
        String selectedCategory = (String) JOptionPane.showInputDialog(
                this,
                "Select Category:",
                "Category",
                JOptionPane.QUESTION_MESSAGE,
                null,
                categories,
                categories[6]);

        return selectedCategory;

    }

    // MODIFIES: this
    // EFFECTS: updates total expense label to reflect current total for pet's month
    public void updateTotalExpense() {
        String month = pet.getMonth();

        totalExpenseLabel.setText(
                "Total Expense for " + month + ": " + pet.getExpenses().totalExpenses(month));
    }

    // effects: adds newly added Expense to viewAllExpenses()
    public void refreshExpense() {

        DefaultTableModel model = (DefaultTableModel) expenseTable.getModel();
        model.setRowCount(0);

        for (Expense e : pet.getExpenses().getExpenses()) {
            model.addRow(new Object[] {
                    e.getMonth(),
                    e.getAmount(),
                    e.getCategory(),
            });
        }

    }

    // effects: lists all Expense with amount and month
    public void viewAllExpense() {

        String[] columns = { "Month", "Amount", "Category" };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        expenseTable = new JTable(model);

        sorter = new TableRowSorter<>(model);
        sorter.setComparator(1, Comparator.comparingInt(a -> Integer.parseInt(a.toString())));
        expenseTable.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(expenseTable);

        viewExpensePanel.add(scroll, BorderLayout.CENTER);

    }

    // MODIFIES: this
    // EFFECTS: adds total expense label for pet's month to the bottom of the expense panel
    public void totalExpenseLabel() {
        String month = pet.getMonth();
        totalExpenseLabel = new JLabel("Total Expense for " + month + ": " + pet.getExpenses().totalExpenses(month));
        totalExpenseLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewExpensePanel.add(totalExpenseLabel, BorderLayout.SOUTH);

    }

    // MODIFIES: this
    // EFFECTS: constructs pie chart panel and adds it to the frame
    public void pieChartPanel() {

        pieChartPanel = new JPanel(new BorderLayout());
        pieChartPanel.setBackground(Color.pink);

        pieChart = new PieChart(categoryMap, totalExpense);
        pieChart.setBackground(Color.pink);

        pieChartPanel.add(pieChart, BorderLayout.CENTER);

        add(pieChartPanel);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //
    }

}
