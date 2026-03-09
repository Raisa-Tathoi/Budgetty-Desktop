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
    private BudgetApp ba;
    

    // Constructs main window
    // EFFECTS: sets up window in which the BudgetApp is displayed
    public BudgetFrame() {
        
        JFrame frame = new JFrame("Budget Friend");
        frame.setSize(1000, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        centreOnScreen();

        ImageIcon icon = new ImageIcon("images/cat.png");
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledIcon, SwingConstants.CENTER);

        

        JLabel label = new JLabel("Welcome to your Budget Friend!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        
        frame.add(label, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setBackground(Color.getHSBColor(0.28f, 0.2f, 0.941f));
        panel.add(imageLabel, BorderLayout.CENTER);

        frame.add(panel);

        frame.setVisible(true);
    }


   // Centres frame on desktop
    // MODIFIES: this
    // EFFECTS: location of frame is set so frame is centred on desktop
    private void centreOnScreen() {
        Dimension scrn = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((scrn.width - getWidth()) / 2, (scrn.height - getHeight()) / 2);
    }

}
