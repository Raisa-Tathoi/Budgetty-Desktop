package ui.GUI;

import java.awt.*;
import javax.swing.*;
import model.*;

public class PetFrame extends JFrame {

    private Pet pet;

    // creates new Pet frame
    public PetFrame(Pet pet) {
        this.pet = pet;
        setTitle("Pet");
        setSize(500, 500);
        setBackground(Color.pink);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        renderPet();

        setVisible(true);
    }
    
    // EFFECTS: renders pet image
    public void renderPet() {

        ImageIcon icon = new ImageIcon("images/cat.png");
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledIcon, SwingConstants.CENTER);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(imageLabel);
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

    }

    //effects: displays pet's health bar
    public void displayHealthBar() {

    }

    //effects: button to refresh health
    public void refreshHealth() {
        
    }

    
}
