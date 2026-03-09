package ui.GUI;

import java.awt.*;
import javax.swing.*;
import model.*;
import ui.BudgetApp;

/*
 * Represents the main window in which the BudgetApp is displayed
 */
public class BudgetUIFrame extends JFrame {

    private Pet pet;
    private BudgetApp ba;
    

    // Constructs main window
    // EFFECTS: sets up window in which the BudgetApp is displayed
    public BudgetUIFrame() {
        
        JFrame frame = new JFrame("Budget Friend");
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        centreOnScreen();

        ImageIcon icon = new ImageIcon("images/cat.png");
        Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledIcon);

        

        JLabel label = new JLabel("Welcome to your Budget Friend!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        
        frame.add(label, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setBackground(Color.getHSBColor(0f, 0.2f, 0.96f));
        panel.add(imageLabel, SwingConstants.CENTER);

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
