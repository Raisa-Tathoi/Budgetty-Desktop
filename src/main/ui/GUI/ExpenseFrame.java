package ui.GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import model.*;

public class ExpenseFrame extends JFrame implements ActionListener {

    private JPanel viewExpensePanel;
    private JPanel pieChartPanel;
    private Pet pet;
    private JButton addExpenseButton;
    private JTable ExpenseTable;
    private JLabel totalExpenseLabel;
    private JComboBox<String> monthFilter;
    private JPanel topPanel;
    private TableRowSorter<DefaultTableModel> sorter;

    private JComboBox<String> categoryFilter;
    private PieChart pieChart;
    private int totalExpense;
    private Map<String, Integer> categoryMap;

    private Runnable onUpdate;

    // creates new Expense frame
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
        PieChartPanel();

        setVisible(true);
    }

    // effects: renders addExpense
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

    // effects: creates a top panel that has the add button and filter button
    public void addTopPanel() {
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        addExpenseButton();
        createMonthFilter();
        createCategoryFilter();
        viewExpensePanel.add(topPanel, BorderLayout.NORTH);
    }

    // effects: creates a filter button that filters using month
    public void createCategoryFilter() {
        String[] categories = { "All", "Food", "Transport", "Entertainment", "Bills", "Shopping", "Household",
                "Miscellaneous" };
        categoryFilter = new JComboBox<>(categories);

        categoryFilter.addActionListener(e -> filterCategory());

        topPanel.add(new JLabel("Category:"));
        topPanel.add(categoryFilter);
    }

    // effects: filters by category
    public void filterCategory() {

        String selectedCat = (String) categoryFilter.getSelectedItem();

        if (selectedCat.equalsIgnoreCase("All")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter(selectedCat, 2));
        }
    }

    // effects: creates a filter button that filters by using month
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

    // effects: filter table using selected month
    public void filterTable() {
        String selectedMonth = (String) monthFilter.getSelectedItem();

        if (selectedMonth.equalsIgnoreCase("All")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)^" + selectedMonth, 0));
        }
    }

    // Effects: creates a button with actionlistener call to add Expense
    public void addExpenseButton() {
        addExpenseButton = new JButton("Add Expense");
        addExpenseButton.addActionListener(e -> addExpense());
        topPanel.add(addExpenseButton);

    }

    // effects: pop-up dialogue box to addExpense, asking for month and amount
    public void addExpense() {
        String amountStr = JOptionPane.showInputDialog("Enter Expense amount:");
        int amount = Integer.parseInt(amountStr);

        String month = JOptionPane.showInputDialog("Enter month:");
        String lowerMonth = month.toLowerCase();
        String formattedMonth = lowerMonth.substring(0, 1).toUpperCase() + lowerMonth.substring(1);

        String category = selectCategory();
        Expense Expense = new Expense(amount, formattedMonth, category);
        pet.getExpenses().add(Expense);

        refreshExpense();
        updateTotalExpense();
        updateData();
        pieChart.repaint();
        onUpdate.run();

        JOptionPane.showMessageDialog(this, "Expense added!");
    }

    public void updateData() {
        createCategoryMap();
        totalExpense = total();
        if (pieChart != null) {
            pieChart.update(categoryMap, totalExpense);
            pieChart.repaint();
        }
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

    private int total() {
        totalExpense = 0;
        for (int value : categoryMap.values()) {
            totalExpense += value;
        }

        return totalExpense;

    }

    // effects: displays drop down option to select category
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

    // effects: updates total Expense once new Expense is added
    public void updateTotalExpense() {
        String month = pet.getMonth();

        totalExpenseLabel.setText(
                "Total Expense for " + month + ": " +
                        pet.getExpenses().totalExpenses(month));
    }

    // effects: adds newly added Expense to viewAllExpenses()
    public void refreshExpense() {

        DefaultTableModel model = (DefaultTableModel) ExpenseTable.getModel();
        model.setRowCount(0);

        for (Expense i : pet.getExpenses().getExpenses()) {
            model.addRow(new Object[] {
                    i.getMonth(),
                    i.getAmount(),
                    i.getCategory(),
            });
        }

    }

    // effects: lists all Expense with amount and month
    public void viewAllExpense() {

        String[] columns = { "Month", "Amount", "Category" };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        ExpenseTable = new JTable(model);

        sorter = new TableRowSorter<>(model);
        ExpenseTable.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(ExpenseTable);

        viewExpensePanel.add(scroll, BorderLayout.CENTER);

    }

    public void totalExpenseLabel() {
        String month = pet.getMonth();
        totalExpenseLabel = new JLabel("Total Expense for " + month + ": " + pet.getExpenses().totalExpenses(month));
        totalExpenseLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewExpensePanel.add(totalExpenseLabel, BorderLayout.SOUTH);

    }

    // effects: renders view Expense
    public void PieChartPanel() {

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
