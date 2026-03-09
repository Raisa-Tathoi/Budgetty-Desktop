package ui.GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.*;

public class IncomeFrame extends JFrame implements ActionListener{

    private JPanel viewIncomePanel;
    private JPanel barGraphPanel;
    private Pet pet;
    private JButton addIncomeButton;
    private JTable incomeTable;

    // creates new income frame
    public IncomeFrame(Pet pet) {
        this.pet = pet;
        setTitle("Income");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2, 10, 0));

        viewIncomePanel();
        barGraphPanel();

        setVisible(true);
    }

    //effects: renders addIncome
    public void viewIncomePanel() {
        viewIncomePanel = new JPanel();
        viewIncomePanel.setBackground(Color.pink);
        viewIncomePanel.setPreferredSize(new Dimension(200, 450));
        viewIncomePanel.setLayout(new BorderLayout());
        add(viewIncomePanel);
        addIncomeButton();
        viewAllIncome();
        

    }

    //effects: renders view income
    public void barGraphPanel() {

        barGraphPanel = new JPanel();
        barGraphPanel.setBackground(Color.pink);
        barGraphPanel.setPreferredSize(new Dimension(200, 450));
        add(barGraphPanel);

    }

    //Effects: creates a button with actionlistener call to add income
    public void addIncomeButton() {
        addIncomeButton = new JButton("Add Income");
        addIncomeButton.addActionListener(e -> addIncome());
        viewIncomePanel.add(addIncomeButton, BorderLayout.NORTH);

    }

    //effects: pop-up dialogue box to addIncome, asking for month and amount
    public void addIncome() {
        String amountStr = JOptionPane.showInputDialog("Enter income amount:");
        int amount = Integer.parseInt(amountStr);

        String month = JOptionPane.showInputDialog("Enter month:");

        Income income = new Income(amount, month);
        pet.getIncomes().add(income);

        refreshIncome();

        JOptionPane.showMessageDialog(this, "Income added!");
    }

    //effects: adds newly added income to viewAllIncomes()
    public void refreshIncome() {

        DefaultTableModel model = (DefaultTableModel) incomeTable.getModel();
        model.setRowCount(0);

        for (Income i : pet.getIncomes().getIncomes()) {
            model.addRow(new Object[]{
                    i.getMonth(),
                    i.getAmount()
            });
        }
        
    }

    // effects: lists all income with amount and month
    public void viewAllIncome() {
        // table
        String[] columns = {"Month", "Amount"};

        DefaultTableModel model = new DefaultTableModel(columns,0);
        incomeTable = new JTable(model);

        JScrollPane scroll = new JScrollPane(incomeTable);

        viewIncomePanel.add(scroll, BorderLayout.CENTER);

    }

    

    @Override
    public void actionPerformed(ActionEvent e) {
        //
    }

    
    
}
