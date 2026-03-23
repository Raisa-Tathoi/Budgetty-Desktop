package ui.GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import model.*;

public class IncomeFrame extends JFrame implements ActionListener {

    private JPanel viewIncomePanel;
    private JPanel barGraphPanel;
    private Pet pet;
    private JButton addIncomeButton;
    private JTable incomeTable;
    private JLabel totalIncomeLabel;
    private JComboBox<String> monthFilter;
    private JPanel topPanel;
    private TableRowSorter<DefaultTableModel> sorter;
    private BarGraph barGraph;
    private Runnable onUpdate;

    // creates new income frame
    public IncomeFrame(Pet pet, Runnable onUpdate) {
        this.pet = pet;
        this.onUpdate = onUpdate;
        setTitle("Income");
        setSize(1000, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridLayout(1, 2, 10, 0));

        viewIncomePanel();
        barGraphPanel();

        setVisible(true);
    }

    // effects: renders addIncome
    public void viewIncomePanel() {
        viewIncomePanel = new JPanel();
        viewIncomePanel.setBackground(Color.pink);
        viewIncomePanel.setPreferredSize(new Dimension(370, 450));
        viewIncomePanel.setLayout(new BorderLayout());
        add(viewIncomePanel);
        addTopPanel();
        viewAllIncome();
        totalIncomeLabel();

    }

    // effects: creates a top panel that has the add button and filter button
    public void addTopPanel() {
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        addIncomeButton();
        createFilter();
        viewIncomePanel.add(topPanel, BorderLayout.NORTH);
    }

    // effects: creates a filter button that filters using month
    public void createFilter() {
        String[] months = {
                "All", "Jan", "Feb", "Mar", "Apr",
                "May", "Jun", "Jul", "Aug",
                "Sep", "Oct", "Nov", "Dec"
        };

        monthFilter = new JComboBox<>(months);

        monthFilter.addActionListener(e -> filterTable());

        topPanel.add(new JLabel("Filter:"));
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

    // Effects: creates a button with actionlistener call to add income
    public void addIncomeButton() {
        addIncomeButton = new JButton("Add Income");
        addIncomeButton.addActionListener(e -> addIncome());
        topPanel.add(addIncomeButton);

    }

    // effects: pop-up dialogue box to addIncome, asking for month and amount
    public void addIncome() {
        String amountStr = JOptionPane.showInputDialog("Enter income amount:");
        int amount = Integer.parseInt(amountStr);

        String month = JOptionPane.showInputDialog("Enter month:");
        String lowerMonth = month.toLowerCase();
        String formattedMonth = lowerMonth.substring(0, 1).toUpperCase() + lowerMonth.substring(1);

        Income income = new Income(amount, formattedMonth);
        pet.getIncomes().add(income);

        refreshIncome();
        updateTotalIncome();
        barGraph.repaint();
        onUpdate.run();
        

        JOptionPane.showMessageDialog(this, "Income added!");
    }



    // effects: updates total income once new income is added
    public void updateTotalIncome() {
        String month = pet.getMonth();

        totalIncomeLabel.setText(
                "Total Income for " + month + ": " +
                        pet.getIncomes().totalIncomes(month));
    }

    // effects: adds newly added income to viewAllIncomes()
    public void refreshIncome() {

        DefaultTableModel model = (DefaultTableModel) incomeTable.getModel();
        model.setRowCount(0);

        for (Income i : pet.getIncomes().getIncomes()) {
            model.addRow(new Object[] {
                    i.getMonth(),
                    i.getAmount()
            });
        }

    }

    // effects: lists all income with amount and month
    public void viewAllIncome() {

        String[] columns = { "Month", "Amount" };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        incomeTable = new JTable(model);

        sorter = new TableRowSorter<>(model);
        incomeTable.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(incomeTable);

        viewIncomePanel.add(scroll, BorderLayout.CENTER);

        refreshIncome();

    }

    public void totalIncomeLabel() {
        String month = pet.getMonth();
        totalIncomeLabel = new JLabel("Total Income for " + month + ": " + pet.getIncomes().totalIncomes(month));
        totalIncomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewIncomePanel.add(totalIncomeLabel, BorderLayout.SOUTH);

    }

    // effects: renders view income
    public void barGraphPanel() {

        barGraphPanel = new JPanel(new BorderLayout());
        barGraphPanel.setBackground(Color.pink);

        barGraph = new BarGraph(pet);
        barGraph.setBackground(Color.pink);

        JButton refreshGraph = new JButton("Refresh Graph after new Expense");
        refreshGraph.addActionListener(e -> barGraph.repaint());

        barGraphPanel.add(refreshGraph, BorderLayout.NORTH);
        barGraphPanel.add(barGraph, BorderLayout.CENTER);

        add(barGraphPanel);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //
    }


}
