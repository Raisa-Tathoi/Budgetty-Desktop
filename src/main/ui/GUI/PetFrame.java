package ui.GUI;

import java.awt.*;
import javax.swing.*;
import model.*;

public class PetFrame extends JFrame {

    private Pet pet;
    private JProgressBar healthBar;
    private JPanel panel;
    private JLabel healthLabel;

    // creates new Pet frame
    public PetFrame(Pet pet) {
        this.pet = pet;
        setTitle("Pet");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        mainPanel();
        displayIntro();
        feedPetButton();
        renderPet();
        displayHealthBar();
        refreshHealthButton();

        setVisible(true);
    }

    //effects: constructs a main panel
    public void mainPanel() {
        panel = new JPanel();
        panel.setBackground(Color.PINK);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        setContentPane(panel);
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

    // effects: feed pet button
    public void feedPetButton() {

    }

    // effects: edit pet name button
    public void editPetName() {

    }

    //effects: edit pet month button
    public void editPetMonth() {

    }

    //effects: displays pet name and month
    public void displayIntro() {
        
        JLabel intro = new JLabel("Hello! I am " + pet.getName() + "!" + "\nHere to help you with your finances for " + pet.getMonth() + ":) ");
        intro.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(intro);

    }

    //effects: displays pet's health bar
    public void displayHealthBar() {
        healthBar = new JProgressBar(-100, 100);

        double health = pet.getHealth();
        int intHealth = (int) Math.round(health);

        healthBar.setValue(intHealth);
        healthBar.setMaximumSize(new Dimension(200, 20));

        healthLabel = new JLabel("Health Score: " + health);

        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        healthBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(healthLabel);
        panel.add(healthBar);


    }

    //refresh balance before trying to refresh health
    //effects: button to refresh health
    public void refreshHealthButton() {

        JButton refreshHealth = new JButton("Refresh Health");
        refreshHealth.addActionListener(e -> refreshHealth());

        refreshHealth.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(refreshHealth);

    }

    public void refreshHealth() {
        double health = pet.getHealth();
        int intHealth = (int) Math.round(health);

        healthBar.setValue(intHealth);
        healthLabel.setText("Health Score: " + health);
    }

    
}
