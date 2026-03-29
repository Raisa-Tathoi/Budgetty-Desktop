package ui.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.*;
import model.Event;
import persistence.*;

/*
 * Represents the main window in which the BudgetApp is displayed
 */
@ExcludeFromJacocoGeneratedReport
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
        setSize(700, 500);

        setLayout(new BorderLayout());
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(screenSize.width - getWidth(), 0);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                savePopUp();
            }
        });

        loadPopUp();

        mainPanel();
        renderMainButtons();
        renderPet();
        saveButton();

        panel.add(Box.createVerticalGlue());

        setVisible(true);

    }

    // MODIFIES: this
    // EFFECTS: constructs and adds main panel with balance label to frame
    public void mainPanel() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.getHSBColor(0.28f, 0.2f, 0.941f));

        JLabel label = new JLabel("Welcome to your Budget Friend!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        add(label, BorderLayout.NORTH);

        panel.add(Box.createVerticalGlue());

        balanceLabel = new JLabel("Balance for " + pet.getMonth() + ": " + pet.balance());
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(balanceLabel);

        add(panel, BorderLayout.CENTER);
    }


    // MODIFIES: this
    // EFFECTS: opens a pop up asking to load previous data;
    //          loads pet if YES, creates new pet if NO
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

    // MODIFIES: this
    // EFFECTS: loads pet from JSON file; creates a default pet if loading fails
    public void loadPet() {
        try {
            pet = jsonReader.read();
            System.out.println("Loaded pet!");
        } catch (Exception e) {
            System.out.println("Unable to load pet, starting new.");
            pet = new Pet("Rosa", "May"); 
        }

    }

    // MODIFIES: this
    // EFFECTS: prompts user to enter a name and month, then creates a new pet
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

    // MODIFIES: this
    // EFFECTS: updates balance label to reflect current pet balance
    public void updateBalance() {
        balanceLabel.setText("Balance for " + pet.getMonth() + ": " + pet.balance());
    }

    // MODIFIES: this
    // EFFECTS: renders scaled pet image and adds it to panel
    public void renderPet() {

        ImageIcon icon = new ImageIcon("images/fun_cat.jpg");
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledIcon, SwingConstants.CENTER);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(imageLabel);
    }

    // MODIFIES: this
    // EFFECTS: renders Main menu buttons (income, expense and pet) and adds them to panel
    public void renderMainButtons() {
        JButton incomeButton = new JButton("Income");
        incomeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(incomeButton);
        incomeButton.addActionListener(e -> new IncomeFrame(pet, this::updateBalance));

        JButton expenseButton = new JButton("Expenses");
        expenseButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(expenseButton);
        expenseButton.addActionListener(e -> new ExpenseFrame(pet, this::updateBalance));

        JButton petButton = new JButton("Pet");
        petButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(petButton);
        petButton.addActionListener(e -> new PetFrame(pet));

    }

    // MODIFIES: this
    // EFFECTS: adds save and quit button to panel
    public void saveButton() {
        saveButton = new JButton("Save and Quit");
        saveButton.addActionListener(e -> savePopUp());
        saveButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(saveButton);

    }

    // EFFECTS: writes pet data to JSON file;
    // prints error message if file not found
    public void savePet() {
        try {
            jsonWriter.open();
            jsonWriter.write(pet);
            jsonWriter.close();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }

    }

    // EFFECTS: opens a pop up asking to save before quitting;
    // saves and quits if YES, quits without saving if NO,
    // returns to application if CANCEL
    public void savePopUp() {
        int result = JOptionPane.showConfirmDialog(
                this,
                "Do you want to save before quitting?",
                "Save & Quit",
                JOptionPane.YES_NO_CANCEL_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            savePet();
            printEvent();
            System.exit(0);
        } else if (result == JOptionPane.NO_OPTION) {
            printEvent();
            System.exit(0);
        } else if (result == JOptionPane.CANCEL_OPTION) {
            return;
        }

    }

    private void printEvent() {
        for (Event event : EventLog.getInstance()) {
                    System.out.println(event);
                }
    }

    // override action performed from actionlistener
    @Override
    public void actionPerformed(ActionEvent e) {

    }

}
