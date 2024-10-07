import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
<<<<<<< HEAD
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileNotFoundException;
=======
import javafx.stage.Stage;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.File;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
>>>>>>> main

public class Level {

    private final AnchorPane root;

    public Level(Stage stage, int level) throws FileNotFoundException {
<<<<<<< HEAD
        // Create a task name based on the room number
        String taskName = "Task" + level;

        // Room instance created depending on the level
        Room room = new Room(level, taskName);  // Pass the task name to the room
        root = new AnchorPane();
        Boolean nextLevelButtonVisibility = false;

        // Check if the next level exists
        File file = new File("resources/Rooms/" + (level + 1));
        if (file.exists()) {
            nextLevelButtonVisibility = true;
        } else {
            System.out.println("That room does not exist in resources/Rooms/");
        }

        // Buttons declarations
        Button moveRightButton = new Button("Move right");
        moveRightButton.setLayoutX(630);
        moveRightButton.setLayoutY(200);
        moveRightButton.setVisible(true);

        Button moveLeftButton = new Button("Move left");
        moveLeftButton.setLayoutX(0);
        moveLeftButton.setLayoutY(200);
        moveLeftButton.setVisible(true);

        Button quitButton = new Button("Quit Game");
        quitButton.setLayoutX(0);
        quitButton.setLayoutY(400);
        quitButton.setVisible(true);

        Button nextLevelButton = new Button("Next level");
        nextLevelButton.setLayoutX(600);
        nextLevelButton.setLayoutY(400);
        nextLevelButton.setVisible(nextLevelButtonVisibility);
=======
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
>>>>>>> main

        // Button simulating completing or winning Level 1
        Button winButton = new Button("Complete Level 1");
        winButton.setLayoutX(200);
        winButton.setLayoutY(300);
<<<<<<< HEAD
        winButton.setVisible(true);

        // Key Button positioning and styling
        ImageView imageView = room.getCurrent().createImageView(); 
        Button keyButton = room.getCurrent().getKeyButton(); 

        // Set the position of the key button
        keyButton.setLayoutX(300);  
        keyButton.setLayoutY(400);  
        // Only visible if the wall still has the key
        keyButton.setVisible(room.getCurrent().hasKey());  
        keyButton.setStyle("-fx-background-color: gold; -fx-font-size: 16px; -fx-text-fill: black;");

        // Add the button to the pane along with the wall image
        Pane pane = new Pane(imageView, keyButton, moveRightButton, moveLeftButton, quitButton, nextLevelButton);
        root.getChildren().add(pane);
=======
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
>>>>>>> main

        // Buttons actions
        moveRightButton.setOnAction(value -> {
            room.moveRight();
<<<<<<< HEAD
            try {
                Pane pane1 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), moveRightButton, moveLeftButton, quitButton, nextLevelButton);
                root.getChildren().add(pane1);
            } catch (FileNotFoundException e) {
=======
            try{
                Pane pane1 = new Pane(room.getCurrent().createImageView(),moveRightButton,moveLeftButton,quitButton,nextLevelButton);
                root.getChildren().add(pane1);
            }catch(FileNotFoundException e) 
            {
>>>>>>> main
                System.out.println("File not found");
            }
        });

        moveLeftButton.setOnAction(value -> {
            room.moveLeft();
<<<<<<< HEAD
            try {
                Pane pane2 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), moveLeftButton, moveRightButton, quitButton, nextLevelButton);
                root.getChildren().add(pane2);
            } catch (FileNotFoundException e) {
=======
            try{
                Pane pane2 = new Pane(room.getCurrent().createImageView(),moveLeftButton,moveRightButton,quitButton,nextLevelButton);
                root.getChildren().add(pane2);
            }catch(FileNotFoundException e) 
            {
>>>>>>> main
                System.out.println("File not found");
            }
        });

        quitButton.setOnAction(value -> {
<<<<<<< HEAD
            Platform.exit();  // Exits the application
        });

        // Verifies if the player has the correct key to move forward
        nextLevelButton.setOnAction(value -> {
            // Use the task name to get the required key color from the KeyProvider
            String requiredKey = room.getKeyProvider().getKey(taskName);
        
            // Check if the player has the correct key in their inventory
            boolean hasKey = room.getInventory().getItems().stream()
                    .anyMatch(item -> item.getName().equals(requiredKey));
        
            if (hasKey) {
                // If the player has the key, move to the next level
                try {
                    Level nextLevel = new Level(stage, level + 1);
                    stage.getScene().setRoot(nextLevel.getLevel());
                } catch (FileNotFoundException e) {
                    System.out.println("FILE NOT FOUND at Level.java nextLevelButton");
                }
            } else {
                // If the player doesn't have the key, display the error message
                System.out.println("You need a " + requiredKey + " key to proceed.");
            }
        });        

        // Simulate winning Level 1 and showing the options to continue or quit
        winButton.setOnAction(value -> {
            winButton.setVisible(false);  
            quitButton.setVisible(true);  
            nextLevelButton.setVisible(true);  
        });
=======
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
        
        // first pane on loading a Room
        ImageView imageView = room.getCurrent().createImageView();
        Pane pane = new Pane(imageView,moveRightButton,moveLeftButton, quitButton, nextLevelButton);
        root.getChildren().add(pane);
>>>>>>> main
    }

    public AnchorPane getLevel() {
        return root;
    }
<<<<<<< HEAD
} // end of class


=======
}
>>>>>>> main
