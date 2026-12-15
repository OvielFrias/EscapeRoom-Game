import javafx.application.Platform;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea; 
import javafx.scene.control.Label; 
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;

import com.fasterxml.jackson.databind.JsonNode;
// import java.io.FileReader;
import com.fasterxml.jackson.databind.ObjectMapper;

import javafx.beans.binding.Bindings;
// import javafx.concurrent.Task;
import javafx.scene.text.Font;

// import java.util.Timer;
// import java.util.TimerTask;

// import javafx.scene.image.ImageView;
import javafx.scene.image.Image;



public class Level {

    private final AnchorPane root;  
    private final TextArea infoBox;  
    private Room room; 
    private InventoryDisplay inventory;
    private int timeLimitInSeconds;
    private JsonNode propertiesNode;
    private JsonNode items;
    private int setLayoutX;
    private int setLayoutY;

   

    public Level(Stage stage, int level) throws FileNotFoundException {
        ObjectMapper mapper = new ObjectMapper();
        // open JSON file for level properties
        try{
            propertiesNode = mapper.readTree(new File("resources/Rooms/"+level+"/properties.json"));
        }catch(IOException ioExc){
            System.out.println("IOException caught: "+ioExc);
        }
        // set json properties into correspoinding level properties
        this.timeLimitInSeconds = propertiesNode.get("timeLimit").asInt();

        //JsonNode itemsNode = mapper.valueToTree(propertiesNode.get("items"));

        items = propertiesNode.path("items");
        for(JsonNode item: items){
        
            System.out.println("X:"+item.get("setLayoutX"));
          //  Image itemImage = new Image(getClass().getResourceAsStream("resources/Items/"+item.get("path")));
        }



        //getStylesheets().add(getClass().getResource("resources/CSS/level.css").toExternalForm());
        root = new AnchorPane();
        root.setPrefWidth(1000);
        root.setPrefHeight(530);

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
        inventory = new InventoryDisplay(10, infoBox);
        inventory.getInventoryBox().setPrefWidth(250); 
        inventory.getInventoryBox().setPrefHeight(200); 
        AnchorPane.setRightAnchor(inventory.getInventoryBox(), 10.0); 
        AnchorPane.setTopAnchor(inventory.getInventoryBox(), 10.0); 
        root.getChildren().add(inventory.getInventoryBox());


        // // Create the InventoryDisplay
        // Inventory inventory = new Inventory(10, infoBox);
        // inventoryDisplay = new InventoryDisplay(inventory);
        // AnchorPane.setRightAnchor(inventoryDisplay.getInventoryBox(), 50.0);
        // AnchorPane.setTopAnchor(inventoryDisplay.getInventoryBox(), 20.0); 
        // root.getChildren().add(inventoryDisplay.getInventoryBox());

        // Initialize the Room instance
        room = new Room(level, taskName, infoBox, inventory);

       /* // Example: Add a puzzle to wall1 in level 1
        if (level == 1) {
            room.setupPuzzle(room.getCurrent(), new SimplePuzzle("Solve this riddle: I speak without a mouth and hear without ears. What am I?", "Echo"));
        }*/

        // Set up the clock
        Label clockLabel = new Label("PLACEHOLDER CLOCK");
        TimeCounter timerTask = new TimeCounter(true,this.timeLimitInSeconds,clockLabel,800,40,false);
        Thread thread = new Thread(timerTask);
        thread.setDaemon(true);
        thread.start();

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
        // Button doorButton = room.getCurrent().getDoorButton();
        // doorButton.setVisible(false);
        // switch (level) {
        //     case 1:
        //         nextLevelButton.setVisible(false);
        //         doorButton.setVisible(room.getCurrent().hasDoor());  
        //         doorButton.setOnAction(_ -> { nextLevelButton.fire(); });
        //         break;
        //     case 2:
        //         break;
        //     case 3:
        //         break;
        //     default:
        //         break;
        // }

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

        Group group = room.getCurrent().getItemProvider().getGroup();
        group.setVisible(room.getCurrent().getItemProvider().hasItems());



        // Add content to a pane and attach it to the root
        //Pane pane = new Pane(imageView, keyButton, moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel, group);
        Pane pane = new Pane( imageView,moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel, group);

        AnchorPane.setLeftAnchor(pane, 0.0);  
        AnchorPane.setRightAnchor(pane, 270.0);  
        root.getChildren().add(pane);


        moveRightButton.setOnAction(ActionHandler.moveRightInteraction(room, root, infoBox, moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel));

        moveLeftButton.setOnAction(ActionHandler.moveLeftInteraction(room, root, infoBox, moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel));

        if (level == 1) {
            Button stairs = room.getCurrent().getItemProvider().getStairButton();
            if (stairs != null) { 
                stairs.setOnAction(ActionHandler.stairsInteraction(room, root, pane, infoBox, taskName, stage, level, inventory));
            } else {
                System.out.println("Stairs button is null for Level " + level);
            }
        }
        

        quitButton.setOnAction(_ -> {
            infoBox.appendText("Game quit.\n");  
            Platform.exit();  
        });

        // Check if the player has the correct key and set up moving to next level
        nextLevelButton.setOnAction(ActionHandler.nextLevelInteraction(room, taskName, infoBox, stage, level));


        winButton.setOnAction(_ -> {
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
