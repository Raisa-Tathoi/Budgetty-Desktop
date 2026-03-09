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
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }
    
    
}
