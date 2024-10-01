import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FirstLevel {

    private final AnchorPane root;

    public FirstLevel(Stage stage) {
        root = new AnchorPane();

        // Button simulating completing or winning Level 1
        Button winButton = new Button("Complete Level 1");

        // Button to advance to Level 2
        Button continueToLevel2Button = new Button("Continue to Level 2");
        continueToLevel2Button.setVisible(false); // Hidden until the player wins Level 1
        continueToLevel2Button.setOnAction(value -> {
            continueToLevel2Button.setOnAction(null);
            SecondLevel secondLevel = new SecondLevel(stage);
            stage.getScene().setRoot(secondLevel.getSecondLevel());
        });

        // Button to quit the game
        Button quitButton = new Button("Quit Game");
        quitButton.setVisible(false); // Hidden until the player wins Level 1
        quitButton.setOnAction(value -> {
            Platform.exit(); // Exits the application
        });

        // Simulate winning Level 1 and showing the options to continue or quit
        winButton.setOnAction(value -> {
            winButton.setVisible(false); // Hide the "win" button
            continueToLevel2Button.setVisible(true); // Show the continue button
            quitButton.setVisible(true); // Show the quit button
        });

        VBox vbox = new VBox(winButton, continueToLevel2Button, quitButton);
        root.getChildren().add(vbox);
    }

    public AnchorPane getFirstLevel() {
        return root;
    }
}
