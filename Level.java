import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Level {

    private final AnchorPane root;

    public Level(Stage stage, int level) throws FileNotFoundException {
        // room instance created depending on the level
        Room room = new Room(level); 
        root = new AnchorPane();

        // Button simulating completing or winning Level 1
        Button winButton = new Button("Complete Level 1");

        // Button to advance to Level 2

        // Button continueToLevel2Button = new Button("Continue to Level 2");
        // continueToLevel2Button.setVisible(false); // Hidden until the player wins Level 1
        // continueToLevel2Button.setOnAction(value -> {
        //     continueToLevel2Button.setOnAction(null);
        //     SecondLevel secondLevel = new SecondLevel(stage);
        //     stage.getScene().setRoot(secondLevel.getSecondLevel());
        // });

        // Button to quit the game
        Button quitButton = new Button("Quit Game");
        quitButton.setVisible(false); // Hidden until the player wins Level 1
        quitButton.setOnAction(value -> {
            Platform.exit(); // Exits the application
        });

        // Directional buttons declaration
        Button moveRightButton = new Button("Move right");
        moveRightButton.setLayoutX(630);
        moveRightButton.setLayoutY(200);
        moveRightButton.setVisible(true); 

        Button moveLeftButton = new Button("Move left");
        moveLeftButton.setVisible(true); 
        moveLeftButton.setLayoutX(0);
        moveLeftButton.setLayoutY(200);
        moveLeftButton.setVisible(true); 

        // Directional buttons action
        moveRightButton.setOnAction(value -> {
            room.moveRight();
            try{
                Pane pane1 = new Pane(room.getCurrent().createImageView(),moveRightButton,moveLeftButton,quitButton);
                root.getChildren().add(pane1);
            }catch(FileNotFoundException e) 
            {
                System.out.println("File not found");
            }
        });

        moveLeftButton.setOnAction(value -> {
            room.moveLeft();
            try{
                Pane pane2 = new Pane(room.getCurrent().createImageView(),moveLeftButton,moveRightButton,quitButton);
                root.getChildren().add(pane2);
            }catch(FileNotFoundException e) 
            {
                System.out.println("File not found");
            }
        });

        // Simulate winning Level 1 and showing the options to continue or quit
        // winButton.setOnAction(value -> {
        //     winButton.setVisible(false); // Hide the "win" button
        //     continueToLevel2Button.setVisible(true); // Show the continue button
        //     quitButton.setVisible(true); // Show the quit button
        // });
        
        //Pane pane = new Pane(winButton, continueToLevel2Button, quitButton);
      
        ImageView imageView = room.getCurrent().createImageView();
        Pane pane = new Pane(imageView,moveRightButton,moveLeftButton, quitButton);
        root.getChildren().add(pane);
    }

    public AnchorPane getLevel() {
        return root;
    }
}