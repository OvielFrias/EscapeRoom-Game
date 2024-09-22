

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EscapeRoom {
    public static void main(String[] args) {
        // Create a window with the title "Game Menu"
        JFrame frame = new JFrame("Game Menu");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Creates the Title with a font size of 24 and centers in the window
        JLabel gameTitle = new JLabel("Escape Room", JLabel.CENTER);  
        gameTitle.setFont(new Font("Serif", Font.BOLD, 24));  
        frame.add(gameTitle, BorderLayout.CENTER);  

        // Create start and exit buttons
        JButton startButton = new JButton("Start");
        JButton exitButton = new JButton("Exit");

        // Add action listeners to buttons
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Start button pressed");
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
        javax.swing.JPanel buttonPanel = new javax.swing.JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(exitButton);

        // Add the button panel to the bottom of the layout
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Make the frame visible
        frame.setVisible(true);
    }
}



