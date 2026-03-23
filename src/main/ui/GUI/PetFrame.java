package ui.gui;

import java.awt.*;
import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.*;

/*
 * Represents the Pet window displaying pet info, health, and actions
 */
@ExcludeFromJacocoGeneratedReport
public class PetFrame extends JFrame {

    private Pet pet;
    private JProgressBar healthBar;
    private JPanel panel;
    private JLabel healthLabel;
    private JLabel icon;

    // EFFECTS: sets up Pet window positioned at bottom right of screen
    public PetFrame(Pet pet) {
        this.pet = pet;
        setTitle("Pet");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(screenSize.width - getWidth(), screenSize.height - getHeight());

        mainPanel();
        panel.add(Box.createVerticalGlue());
        displayIntro();
        feedPetButton();
        renderPet();
        displayHealthBar();
        refreshHealthButton();

        panel.add(Box.createVerticalGlue());

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: constructs and sets main panel with vertical box layout
    public void mainPanel() {
        panel = new JPanel();
        panel.setBackground(Color.getHSBColor(0.60f, 0.308f, 0.992f));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        setContentPane(panel);

        
    }

    // MODIFIES: this
    // EFFECTS: renders pet icon based on current health and adds it to panel
    public void renderPet() {
        icon = new JLabel(getPetIcon(), SwingConstants.CENTER);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(icon);
    }

    // EFFECTS: returns a scaled pet icon; happy if health > 0, sad otherwise
    private ImageIcon getPetIcon() {
        String imagePath = null;

        if (pet.getHealth() > 0) {
            imagePath = "images/happy_cat.gif";
        } else {
            imagePath = "images/sad_cat.gif";
        }

        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        return new ImageIcon(img);

    }

    // MODIFIES: this
    // EFFECTS: adds a feed button that feeds the pet and refreshes health display
    public void feedPetButton() {
        JButton feedPetButton = new JButton("Feed Me!");
        feedPetButton.addActionListener(e -> {
            pet.feed();
            refreshHealth();
        });

        feedPetButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(feedPetButton);
    }

    // MODIFIES: this
    // EFFECTS: displays pet name and month as an intro label
    public void displayIntro() {

        JLabel intro1 = new JLabel("Hello! I am " + pet.getName() + "! ");
        JLabel intro2 = new JLabel("Here to help you with your finances for " + pet.getMonth() + " :)");
        intro1.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(intro1);
        intro2.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(intro2);

    }

    // MODIFIES: this
    // EFFECTS: displays health bar and health score label based on current pet health
    public void displayHealthBar() {

        double health = pet.getHealth();
        int intHealth = (int) Math.round(health);

        healthBar = new JProgressBar(-100, 100);
        
        healthBar.setValue(intHealth);
        healthBar.setMaximumSize(new Dimension(200, 20));

        healthLabel = new JLabel("Health Score: " + health);

        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        healthBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(healthLabel);
        panel.add(healthBar);

    }

    // MODIFIES: this
    // EFFECTS: adds a refresh button that updates health bar and pet icon
    public void refreshHealthButton() {

        JButton refreshHealth = new JButton("Refresh Health");
        refreshHealth.addActionListener(e -> refreshHealth());

        refreshHealth.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(refreshHealth);

    }

    // MODIFIES: this
    // EFFECTS: updates health bar, health label, and pet icon to reflect current health
    public void refreshHealth() {
        double health = pet.getHealth();
        int intHealth = (int) Math.round(health);

        healthBar.setValue(intHealth);
        healthLabel.setText("Health Score: " + health);
        icon.setIcon(getPetIcon());
    }

}
