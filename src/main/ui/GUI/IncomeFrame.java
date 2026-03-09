package ui.GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import model.*;

public class IncomeFrame extends JFrame implements ActionListener{

    private JPanel addIncomePanel;
    private JPanel viewIncomePanel;
    private Pet pet;

    // creates new income frame
    public IncomeFrame(Pet pet) {
        this.pet = pet;
        setTitle("Income");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        viewIncomePanel();
        barGraphPanel();

        setVisible(true);
    }

    //effects: renders addIncome
    public void viewIncomePanel() {
        addIncomePanel = new JPanel();
        addIncomePanel.setBackground(Color.pink);
        addIncomePanel.setPreferredSize(new Dimension(200, 450));
        add(addIncomePanel);
    }

    //effects: renders view income
    public void barGraphPanel() {

        viewIncomePanel = new JPanel();
        viewIncomePanel.setBackground(Color.pink);
        viewIncomePanel.setPreferredSize(new Dimension(200, 450));
        add(viewIncomePanel);

    }

    //Effects: creates a button with actionlistener call to add income
    public void addIncomeButton() {

    }

    //effects: pop-up dialogue box to addIncome, asking for month and amount
    public void addIncome() {

    }

    //effects: adds newly added income to viewAllIncomes()
    public void refreshIncome() {

    }

    // effects: lists all income with amount and month
    public void viewAllIncome() {

    }

    

    @Override
    public void actionPerformed(ActionEvent e) {
        //
    }

    
    
}
