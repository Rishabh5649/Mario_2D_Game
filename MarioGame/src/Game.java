import java.awt.Color;
import javax.swing.*;

public class Game {
    public static void main(String[] args) {
        // Create the main window (JFrame)
        JFrame window = new JFrame("Mini Mario Game");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add GamePanel to the JFrame directly
        window.add(new GamePanel());  // Directly add the panel to the frame

        // Set the size and make the window visible
        window.setBackground(Color.black);
        window.setSize(640, 350);  // Set the window size explicitly (adjust if needed)
        window.setLocationRelativeTo(null); // Center the window
        window.setResizable(false);
        window.setVisible(true); // Make the window visible
    }
}
