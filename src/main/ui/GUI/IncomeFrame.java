package ui.GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import model.*;

public class IncomeFrame extends JFrame implements ActionListener{

    private JPanel viewIncomePanel;
    private JPanel barGraphPanel;
    private Pet pet;
    private JButton addIncomeButton;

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
        viewIncomePanel = new JPanel();
        viewIncomePanel.setBackground(Color.pink);
        viewIncomePanel.setPreferredSize(new Dimension(200, 450));
        add(viewIncomePanel);
        addIncomeButton();
        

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
        viewIncomePanel.add(addIncomeButton);

    }

    //effects: pop-up dialogue box to addIncome, asking for month and amount
    public void addIncome() {
        JFrame test = new JFrame("Boo!");
        test.setSize(500, 500);
        test.setVisible(true);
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
