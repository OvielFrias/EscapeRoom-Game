import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.File;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Level {

    private final AnchorPane root;

    public Level(Stage stage, int level) throws FileNotFoundException {
        // room instance created depending on the level
        Room room = new Room(level); 
        root = new AnchorPane();
        Boolean nextLevelButtonVisibility = false;

        // check if the next level exists
        File file = new File("resources/Rooms/"+(level+1));
        if(file.exists())
        {
            nextLevelButtonVisibility = true;
        }else{
            System.out.println("That room does not exists in resources/Rooms/");
        }

        
        // Buttons declarations

        // Button simulating completing or winning Level 1
        Button winButton = new Button("Complete Level 1");
        winButton.setLayoutX(200);
        winButton.setLayoutY(300);
        winButton.setVisible(true); 

        // Button to advance to the next level
        Button nextLevelButton = new Button("Continue to the next level");
        nextLevelButton.setLayoutX(600);
        nextLevelButton.setLayoutY(400);
        nextLevelButton.setVisible(nextLevelButtonVisibility); // Hidden until the player wins Level 1

        // Button to quit the game
        Button quitButton = new Button("Quit Game");
        quitButton.setLayoutX(0);
        quitButton.setLayoutY(400);
        quitButton.setVisible(true); // Hidden until the player wins Level 1

        Button moveRightButton = new Button("Move right");
        moveRightButton.setLayoutX(630);
        moveRightButton.setLayoutY(200);
        moveRightButton.setVisible(true); 

        Button moveLeftButton = new Button("Move left");
        moveLeftButton.setLayoutX(0);
        moveLeftButton.setLayoutY(200);
        moveLeftButton.setVisible(true); 

        // Buttons actions
        moveRightButton.setOnAction(value -> {
            room.moveRight();
            try{
                Pane pane1 = new Pane(room.getCurrent().createImageView(),moveRightButton,moveLeftButton,quitButton,nextLevelButton);
                root.getChildren().add(pane1);
            }catch(FileNotFoundException e) 
            {
                System.out.println("File not found");
            }
        });

        moveLeftButton.setOnAction(value -> {
            room.moveLeft();
            try{
                Pane pane2 = new Pane(room.getCurrent().createImageView(),moveLeftButton,moveRightButton,quitButton,nextLevelButton);
                root.getChildren().add(pane2);
            }catch(FileNotFoundException e) 
            {
                System.out.println("File not found");
            }
        });

        quitButton.setOnAction(value -> {
            Platform.exit(); // Exits the application
        });

        nextLevelButton.setOnAction(value -> {
            nextLevelButton.setOnAction(null);
            try{
                Level nextLevel = new Level(stage,level+1);
                stage.getScene().setRoot(nextLevel.getLevel());
            }catch(FileNotFoundException e)
            {
                System.out.println("FILE NOT FOUND at Level.java nextLevelButton");
            }
        });

        //Simulate winning Level 1 and showing the options to continue or quit
        winButton.setOnAction(value -> {
            winButton.setVisible(true); // Hide the "win" button
            quitButton.setVisible(true); // Show the quit button
        });
        
        //Pane pane = new Pane(winButton, continueToLevel2Button, quitButton);
      
        ImageView imageView = room.getCurrent().createImageView();
        Pane pane = new Pane(imageView,moveRightButton,moveLeftButton, quitButton, nextLevelButton);
        root.getChildren().add(pane);
    }

    public AnchorPane getLevel() {
        return root;
    }
}