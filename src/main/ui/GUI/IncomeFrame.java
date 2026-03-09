package ui.GUI;

import java.awt.*;
import javax.swing.*;
import model.*;

public class IncomeFrame extends JFrame {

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

        addIncomePanel();
        viewIncomePanel();

        setVisible(true);
    }

    //effects: renders addIncome
    public void addIncomePanel() {
        addIncomePanel = new JPanel();
        addIncomePanel.setBackground(Color.pink);
        addIncomePanel.setPreferredSize(new Dimension(200, 450));
        add(addIncomePanel);
    }

    //effects: renders view income
    public void viewIncomePanel() {

        viewIncomePanel = new JPanel();
        viewIncomePanel.setBackground(Color.pink);
        viewIncomePanel.setPreferredSize(new Dimension(200, 450));
        add(viewIncomePanel);

    }

    
    
    
}
