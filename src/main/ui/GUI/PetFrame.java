package ui.GUI;

import java.awt.*;
import javax.swing.*;
import model.*;

public class PetFrame extends JFrame {

    private Pet pet;
    private JProgressBar healthBar;
    private JPanel panel;
    private JLabel healthLabel;
    private JLabel icon;

    // creates new Pet frame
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

    // effects: constructs a main panel
    public void mainPanel() {
        panel = new JPanel();
        panel.setBackground(Color.getHSBColor(0.60f, 0.308f, 0.992f));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        setContentPane(panel);

        
    }

    // EFFECTS: renders pet image
    public void renderPet() {

        icon = new JLabel(getPetIcon(), SwingConstants.CENTER);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(icon);

    }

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

    // effects: feed pet button
    public void feedPetButton() {
        JButton feedPetButton = new JButton("Feed Me!");
        feedPetButton.addActionListener(e -> {
            pet.feed();
            refreshHealth();
        });

        feedPetButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(feedPetButton);
    }

    // effects: edit pet name button
    public void editPetName() {

    }

    // effects: edit pet month button
    public void editPetMonth() {

    }

    // effects: displays pet name and month
    public void displayIntro() {

        JLabel intro = new JLabel("Hello! I am " + pet.getName() + "!" + "\nHere to help you with your finances for "
                + pet.getMonth() + ":) ");
        intro.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(intro);

    }

    // effects: displays pet's health bar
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

    // refresh balance before trying to refresh health
    // effects: button to refresh health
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
        icon.setIcon(getPetIcon());
    }

}
