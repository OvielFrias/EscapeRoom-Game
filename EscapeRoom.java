import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.GridLayout;

public class EscapeRoom {
    public static void main(String[] args) {
        // Create a window with the title "Game Menu"
        JFrame frame = new JFrame("Game Menu");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Set window icon (replace with actual path to your icon image)
        ImageIcon icon = new ImageIcon("path/to/icon.png");
        frame.setIconImage(icon.getImage());

        // Create the Title with a font size of 28 and center it
        JLabel gameTitle = new JLabel("Escape Room", JLabel.CENTER);
        gameTitle.setFont(new Font("Serif", Font.BOLD, 28));
        gameTitle.setForeground(Color.WHITE);  // Set the text color

        // Add the title to the frame
        frame.add(gameTitle, BorderLayout.NORTH);

        // Create start and exit buttons with custom styling
        JButton startButton = new JButton("Start");
        startButton.setFont(new Font("Serif", Font.BOLD, 16));
        startButton.setBackground(new Color(0x8BC34A));  // Green button
        startButton.setForeground(Color.WHITE);

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Serif", Font.BOLD, 16));
        exitButton.setBackground(new Color(0xF44336));  // Red button
        exitButton.setForeground(Color.WHITE);

        // Add action listeners to buttons
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Start button pressed");
                // Add code to navigate to the game (this is just a placeholder)
                JFrame gameFrame = new JFrame("Escape Room Game");// next screen or 1st level
                gameFrame.setSize(600, 400);
                gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                gameFrame.setVisible(true);
                frame.dispose(); // Close the menu frame
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Exit button pressed. Exiting...");
                System.exit(0);
            }
        });

        // Create a new panel for the buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 20)); // 1 row, 2 columns, spacing
        buttonPanel.setBackground(new Color(0x2E2E2E)); // Dark background color
        buttonPanel.add(startButton);
        buttonPanel.add(exitButton);

        // Add the button panel to the bottom of the layout
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Set the background color of the frame
        frame.getContentPane().setBackground(new Color(0x424242)); // Dark background

        // Make the frame visible
        frame.setVisible(true);
    }
}
