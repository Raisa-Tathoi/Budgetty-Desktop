package ui.GUI;

import java.awt.*;
import javax.swing.*;
import model.*;

public class ExpenseFrame extends JFrame {

    private JPanel addExpensePanel;
    private JPanel viewExpensePanel;
    private Pet pet;

    // creates new expense frame
    public ExpenseFrame(Pet pet) {
        this.pet = pet;
        setTitle("Expense");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        addExpensePanel();
        viewExpensePanel();

        setVisible(true);
    }

    //effects: renders addExpense
    public void addExpensePanel() {
        addExpensePanel = new JPanel();
        addExpensePanel.setBackground(Color.pink);
        addExpensePanel.setPreferredSize(new Dimension(200, 450));
        add(addExpensePanel);
    }

    //effects: renders view expense
    public void viewExpensePanel() {

        viewExpensePanel = new JPanel();
        viewExpensePanel.setBackground(Color.pink);
        viewExpensePanel.setPreferredSize(new Dimension(200, 450));
        add(viewExpensePanel);

    }

}
