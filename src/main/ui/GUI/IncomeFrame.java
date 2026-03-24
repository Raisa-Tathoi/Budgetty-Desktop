package ui.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.*;

/*
 * Represents the Income window for viewing, adding, and filtering income entries
 */
@ExcludeFromJacocoGeneratedReport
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

    // EFFECTS: sets up Income window with income table and bar graph panels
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

    // MODIFIES: this
    // EFFECTS: constructs income view panel with table, filters, and total label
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

    // MODIFIES: this
    // EFFECTS: constructs top panel with add button and month filter
    public void addTopPanel() {
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        addIncomeButton();
        createFilter();
        viewIncomePanel.add(topPanel, BorderLayout.NORTH);
    }

    /// MODIFIES: this
    // EFFECTS: adds a month filter dropdown to the top panel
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

    // MODIFIES: this
    // EFFECTS: filters income table by selected month; shows all if "All" is selected
    public void filterTable() {
        String selectedMonth = (String) monthFilter.getSelectedItem();

        if (selectedMonth.equalsIgnoreCase("All")) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)^" + selectedMonth, 0));
        }
    }

    // MODIFIES: this
    // EFFECTS: adds an Add Income button to the top panel
    public void addIncomeButton() {
        addIncomeButton = new JButton("Add Income");
        addIncomeButton.addActionListener(e -> addIncome());
        topPanel.add(addIncomeButton);

    }

    // MODIFIES: this
    // EFFECTS: prompts user for income amount and month, adds income to pet,
    //          refreshes table and total label, updates bar graph and balance
    public void addIncome() {
        String amountStr = JOptionPane.showInputDialog("Enter income amount:");
        int amount = Integer.parseInt(amountStr);

        String month = JOptionPane.showInputDialog("Enter month:");
        String formattedMonth = month.substring(0, 1).toUpperCase() + month.substring(1).toLowerCase();

        Income income = new Income(amount, formattedMonth);
        pet.getIncomes().add(income);

        refreshIncome();
        updateTotalIncome();
        barGraph.repaint();
        onUpdate.run();
        

        JOptionPane.showMessageDialog(this, "Income added!");
    }



    // MODIFIES: this
    // EFFECTS: updates total income label to reflect current total for pet's month
    public void updateTotalIncome() {
        String month = pet.getMonth();

        totalIncomeLabel.setText(
                "Total Income for " + month + ": " + pet.getIncomes().totalIncomes(month));
    }

    // MODIFIES: this
    // EFFECTS: clears and redoes income table with all current income entries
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

    // MODIFIES: this
    // EFFECTS: creates income table with Month and Amount columns, populates with existing data
    public void viewAllIncome() {

        String[] columns = { "Month", "Amount" };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        incomeTable = new JTable(model);

        sorter = new TableRowSorter<>(model);
        sorter.setComparator(1, Comparator.comparingInt(a -> Integer.parseInt(a.toString())));
        incomeTable.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(incomeTable);

        viewIncomePanel.add(scroll, BorderLayout.CENTER);

        refreshIncome();

    }

    // MODIFIES: this
    // EFFECTS: adds total income label for pet's month to the bottom of the income panel
    public void totalIncomeLabel() {
        String month = pet.getMonth();
        totalIncomeLabel = new JLabel("Total Income for " + month + ": " + pet.getIncomes().totalIncomes(month));
        totalIncomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewIncomePanel.add(totalIncomeLabel, BorderLayout.SOUTH);

    }

    // MODIFIES: this
    // EFFECTS: constructs bar graph panel with a refresh button and adds it to frame
    public void barGraphPanel() {

        barGraphPanel = new JPanel(new BorderLayout());
        barGraphPanel.setBackground(Color.pink);

        barGraph = new BarGraph(pet);
        barGraph.setBackground(Color.pink);

        JButton refreshGraph = new JButton("Refresh Bar after new Expense");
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
