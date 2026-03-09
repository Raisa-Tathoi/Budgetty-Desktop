package ui.GUI;

import java.awt.*;
import javax.swing.*;
import model.*;
import ui.console.BudgetApp;

/*
 * Represents the main window in which the BudgetApp is displayed
 */
public class BudgetFrame extends JFrame {

    private Pet pet;
    private JPanel panel;
    

    // Constructs main window
    // EFFECTS: sets up window in which the BudgetApp is displayed
    public BudgetFrame() {

        pet = new Pet("Rosa","May");
        
        setTitle("Budget Friend");
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        centreOnScreen();

        mainPanel();

        panel = new JPanel();
        panel.setBackground(Color.getHSBColor(0.28f, 0.2f, 0.941f));

        JLabel label = new JLabel("Welcome to your Budget Friend!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        
        add(label, BorderLayout.NORTH);

        JLabel balanceLabel = new JLabel("Balance: " + pet.balance());
        panel.add(balanceLabel, BorderLayout.NORTH);

        renderMainButtons();
        renderPet();

        add(panel, BorderLayout.CENTER);
        
        setVisible(true);

    }

    //EFFECTS: constructs main panel
    public void mainPanel() {
        
    }

    // EFFECTS: renders pet image
    public void renderPet() {

        ImageIcon icon = new ImageIcon("images/cat.png");
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledIcon, SwingConstants.CENTER);
        panel.add(imageLabel, BorderLayout.CENTER);
    }

    // EFFECTS: renders Main buttons (income, expense, pet)
    public void renderMainButtons() {
        JButton incomeButton = new JButton("Income");
        JButton expenseButton = new JButton("Expenses");
        JButton petButton = new JButton("Pet");

        panel.add(incomeButton);
        panel.add(expenseButton);
        panel.add(petButton);
    }



   // Centres frame on desktop
    // MODIFIES: this
    // EFFECTS: location of frame is set so frame is centred on desktop
    private void centreOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }

}
