import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea; 
import javafx.scene.control.Label; 
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import javafx.beans.binding.Bindings;
import javafx.concurrent.Task;
import javafx.scene.text.Font;

import java.util.Timer;
import java.util.TimerTask;

import javafx.scene.image.ImageView;
import javafx.scene.image.Image;



public class Level {

    private final AnchorPane root;  
    private final TextArea infoBox;  
    private Room room; 
    private InventoryDisplay inventoryDisplay;

    public Level(Stage stage, int level) throws FileNotFoundException {
        //getStylesheets().add(getClass().getResource("resources/CSS/level.css").toExternalForm());
        root = new AnchorPane();

        // Initialize the TextArea for displaying messages
        infoBox = new TextArea();
        infoBox.setEditable(false);
        infoBox.setPrefWidth(250);
        infoBox.setPrefHeight(400);
        AnchorPane.setRightAnchor(infoBox, 10.0);
        AnchorPane.setTopAnchor(infoBox, 200.0);
        AnchorPane.setBottomAnchor(infoBox, 10.0);
        infoBox.setText("You wake up in a mysterious room!\nSearch the room to find clues.\n");

        // Add the text box to the root layout 
        root.getChildren().add(infoBox);

        // Create a task name based on the room number
        String taskName = "Task" + level;


        // Create the InventoryDisplay
        Inventory inventory = new Inventory(10, infoBox);
        inventoryDisplay = new InventoryDisplay(inventory);
        AnchorPane.setRightAnchor(inventoryDisplay.getInventoryBox(), 50.0);
        AnchorPane.setTopAnchor(inventoryDisplay.getInventoryBox(), 20.0); 
        root.getChildren().add(inventoryDisplay.getInventoryBox());

        // Initialize the Room instance
        room = new Room(level, "Task" + level, infoBox, inventory, inventoryDisplay);

        // Set up the clock
        Label clockLabel = new Label("PLACEHOLDER CLOCK");
        clockLabel.setFont(new Font("Arial",24));
        TimeCounter timerTask = new TimeCounter(true,100);
        timerTask.setupTickTock();
        clockLabel.textProperty().bind( Bindings.convert(timerTask.messageProperty()));
        clockLabel.setPrefWidth(800);
        clockLabel.setPrefHeight(40);

        Thread thread = new Thread(timerTask);
        thread.setDaemon(true);
        thread.start();

        // Make countdown clock
        Label remainingTimeLabel = new Label("REMAINING TIME");
        remainingTimeLabel.setFont(new Font("Arial",24));
        TimeCounter remainingTimeTask = new TimeCounter(false,100);
        remainingTimeTask.setupTickTock();
        remainingTimeLabel.textProperty().bind(Bindings.convert(remainingTimeTask.messageProperty()));
        remainingTimeLabel.setPrefWidth(800);
        remainingTimeLabel.setPrefHeight(100);

        Thread trd = new Thread(remainingTimeTask);
        trd.setDaemon(true);
        trd.start();

        AnchorPane.setLeftAnchor(remainingTimeLabel, 100.0);
        AnchorPane.setBottomAnchor(remainingTimeLabel, 50.0);
        root.getChildren().add(remainingTimeLabel);

        AnchorPane.setRightAnchor(clockLabel, 100.0);
        AnchorPane.setTopAnchor(clockLabel, 10.0);
        AnchorPane.setBottomAnchor(clockLabel, 100.0);
        root.getChildren().add(clockLabel);

        // Check if the next level exists
        Boolean nextLevelButtonVisibility = false;
        File file = new File("resources/Rooms/" + (level + 1));
        if (file.exists()) {
            nextLevelButtonVisibility = true;
        } else {
            System.out.println("That room does not exist in resources/Rooms/");
        }

        // Button declarations
        Button moveRightButton = new Button();
        Image rightImage = new Image(getClass().getResourceAsStream("resources/Navigation/rightArrowSprite.png"));
        ImageView rightImageView = new ImageView(rightImage);
        moveRightButton.setGraphic(rightImageView);
        moveRightButton.setBackground(null);
        moveRightButton.setLayoutX(650);  
        moveRightButton.setLayoutY(200);
        moveRightButton.setVisible(true);

        Button moveLeftButton = new Button();
        Image leftImage = new Image(getClass().getResourceAsStream("resources/Navigation/leftArrowSprite.png"));
        ImageView leftImageView = new ImageView(leftImage);
        moveLeftButton.setGraphic(leftImageView);
        moveLeftButton.setBackground(null);
        moveLeftButton.setLayoutX(10);  
        moveLeftButton.setLayoutY(200);
        moveLeftButton.setVisible(true);

        Button quitButton = new Button("Quit Game");
        quitButton.setLayoutX(10);
        quitButton.setLayoutY(430);
        quitButton.setVisible(true);

        Button nextLevelButton = new Button("Next level");
        nextLevelButton.setLayoutX(650);  
        nextLevelButton.setLayoutY(500);
        nextLevelButton.setVisible(nextLevelButtonVisibility);

        // Button simulating completing or winning Level 1
        Button winButton = new Button("Complete Level 1");
        winButton.setLayoutX(400);
        winButton.setLayoutY(300);
        winButton.setVisible(true);

        // Get the current room content
        Button doorButton = room.getCurrent().getDoorButton();
        doorButton.setVisible(false);
        switch (level) {
            case 1:
                nextLevelButton.setVisible(false);
                doorButton.setVisible(room.getCurrent().hasDoor());  
                doorButton.setOnAction(value -> {
                    nextLevelButton.fire();
                });
                break;
            case 2:
                break;
            case 3:
                break;
            default:
                break;
        }

        // Key Button positioning and styling
        ImageView imageView = room.getCurrent().createImageView(); 
        Button keyButton = room.getCurrent().getKeyButton(); 
        Image key1Image = new Image(getClass().getResourceAsStream("resources/Items/key1.png"));
        ImageView key1ImageView = new ImageView(key1Image);
        keyButton.setGraphic(key1ImageView);
        keyButton.setLayoutX(350);  
        keyButton.setLayoutY(430);  
        keyButton.setVisible(room.getCurrent().hasKey());  
        keyButton.setStyle("-fx-background-color: null; -fx-font-size: 16px; -fx-text-fill: black;");

        // Add content to a pane and attach it to the root
        Pane pane = new Pane(imageView, keyButton, doorButton, moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel, remainingTimeLabel);
        AnchorPane.setLeftAnchor(pane, 0.0);  
        AnchorPane.setRightAnchor(pane, 270.0);  
        root.getChildren().add(pane);

        // Button actions
        moveRightButton.setOnAction(value -> {
            room.moveRight();
            try {
                Pane pane1 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), room.getCurrent().getDoorButton(), moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel, remainingTimeLabel);
                AnchorPane.setLeftAnchor(pane1, 0.0);
                AnchorPane.setRightAnchor(pane1, 270.0);  
                root.getChildren().add(pane1);
            } catch (FileNotFoundException e) {
                infoBox.appendText("File not found.\n");  
            }
        });

        moveLeftButton.setOnAction(value -> {
            room.moveLeft();
            try {
                Pane pane2 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), room.getCurrent().getDoorButton(), moveLeftButton, moveRightButton, quitButton, nextLevelButton, clockLabel, remainingTimeLabel);
                AnchorPane.setLeftAnchor(pane2, 0.0);
                AnchorPane.setRightAnchor(pane2, 270.0);  
                root.getChildren().add(pane2);
            } catch (FileNotFoundException e) {
                infoBox.appendText("File not found.\n");  
            }
        });

        quitButton.setOnAction(value -> {
            infoBox.appendText("Game quit.\n");  
            Platform.exit();  
        });

        // Check if the player has the correct key and set up moving to next level
        nextLevelButton.setOnAction(value -> {
            String requiredKey = room.getKeyProvider().getKey(taskName) + " Key";
            boolean hasKey = room.getInventory().getItems().stream()
                    .anyMatch(item -> item.getName().equals(requiredKey));
        
            if (hasKey) {
                infoBox.appendText("Correct key: " + requiredKey + "\n"); 
                try {
                    Level nextLevel = new Level(stage, level + 1);
                    stage.getScene().setRoot(nextLevel.getLevel());
                } catch (FileNotFoundException e) {
                    infoBox.appendText("FILE NOT FOUND at Level.java nextLevelButton\n");
                }
            } else {
                infoBox.appendText("You need a " + requiredKey + " key to proceed.\n");
            }
        });

        winButton.setOnAction(value -> {
            winButton.setVisible(false);
            quitButton.setVisible(true);
            nextLevelButton.setVisible(true);
            infoBox.appendText("Level completed!\n"); 
        });
    }

    public AnchorPane getLevel() {
        return root;
    }
} // end of class
