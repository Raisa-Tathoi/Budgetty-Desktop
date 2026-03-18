package ui.GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

import javax.swing.*;
import model.*;
import persistence.*;

/*
 * Represents the main window in which the BudgetApp is displayed
 */
public class BudgetFrame extends JFrame implements ActionListener {

    private Pet pet;
    private JPanel panel;
    private JLabel balanceLabel;
    private JButton saveButton;

    private static final String JSON_STORE = "./data/pet.json";
    private JsonWriter jsonWriter = new JsonWriter(JSON_STORE);
    private JsonReader jsonReader = new JsonReader(JSON_STORE);

    // Constructs main window
    // EFFECTS: sets up window in which the BudgetApp is displayed
    public BudgetFrame() {

        pet = new Pet("Rosa", "May");

        setTitle("Budget Friend");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                savePopUp();
            }
        });

        setLayout(new BorderLayout());
        centreOnScreen();

        loadPopUp();

        mainPanel();
        renderMainButtons();
        renderPet();
        saveButton();

        setVisible(true);

    }

    // effects: saves pet and quits application
    public void saveButton() {
        saveButton = new JButton("Save and Quit");
        saveButton.addActionListener(e -> savePopUp());
        saveButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(saveButton);

    }

    // effects: saving pet
    public void savePet() {
        try {
            jsonWriter.open();
            jsonWriter.write(pet);
            jsonWriter.close();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }

    }

    // effects: opens a pop up window when trying to close the application that asks
    // to save or no
    public void savePopUp() {
        int result = JOptionPane.showConfirmDialog(
                this,
                "Do you want to save before quitting?",
                "Save & Quit",
                JOptionPane.YES_NO_CANCEL_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            savePet();
            System.exit(0);
        } else if (result == JOptionPane.NO_OPTION) {
            System.exit(0);
        } else if (result == JOptionPane.CANCEL_OPTION) {
            return;
        }

    }

    // effects: customize pet
    public void customizePet() {
        String name = JOptionPane.showInputDialog(
                this,
                "What would you like to name your money friend?");

        String month = JOptionPane.showInputDialog(
                this,
                "What month is your pet responsible for?");

        pet = new Pet(name, month);

        JOptionPane.showMessageDialog(
                this,
                "Hello! I am " + name + "!\nHere to help you track your finances for " + month + "!");
    }

    // effects: loading pop up
    public void loadPopUp() {
        int result = JOptionPane.showConfirmDialog(
                this,
                "Load previous progress?",
                "Load",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            loadPet();
        } else {
            customizePet();
        }

    }

    // effects: load pet
    public void loadPet() {
        try {
            JsonReader reader = new JsonReader("./data/pet.json");
            pet = reader.read();
            System.out.println("Loaded pet!");
        } catch (Exception e) {
            System.out.println("Unable to load pet, starting new.");
            pet = new Pet("Rosa", "May"); // fallback
        }

    }

    // EFFECTS: constructs main panel
    public void mainPanel() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.getHSBColor(0.28f, 0.2f, 0.941f));

        JLabel label = new JLabel("Welcome to your Budget Friend!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));

        add(label, BorderLayout.NORTH);

        balanceLabel = new JLabel("Balance for " + pet.getMonth() + ": " + pet.balance());
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(balanceLabel);
        updateBalanceButton();

        add(panel, BorderLayout.CENTER);
    }

    // effects: updates balance
    public void updateBalance() {
        balanceLabel.setText("Balance for " + pet.getMonth() + ": " + pet.balance());
    }

    // effects: creates refresh balance button
    public void updateBalanceButton() {
        JButton updateBalanceButton = new JButton("Refresh Balance");
        updateBalanceButton.addActionListener(e -> updateBalance());
        updateBalanceButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(updateBalanceButton);

    }

    // EFFECTS: renders pet image
    public void renderPet() {

        ImageIcon icon = new ImageIcon("images/cat.png");
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledIcon, SwingConstants.CENTER);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(imageLabel);
    }

    // EFFECTS: renders Main buttons (income, expense, pet)
    public void renderMainButtons() {
        JButton incomeButton = new JButton("Income");
        incomeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(incomeButton);
        incomeButton.addActionListener(e -> new IncomeFrame(pet));

        JButton expenseButton = new JButton("Expenses");
        expenseButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(expenseButton);
        expenseButton.addActionListener(e -> new ExpenseFrame(pet));

        JButton petButton = new JButton("Pet");
        petButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(petButton);
        petButton.addActionListener(e -> new PetFrame(pet));

    }

    // Centres frame on desktop
    // MODIFIES: this
    // EFFECTS: location of frame is set so frame is centred on desktop
    private void centreOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }

    // override action performed from actionlistener
    @Override
    public void actionPerformed(ActionEvent e) {

    }

}
