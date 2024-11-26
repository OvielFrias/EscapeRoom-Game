import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ActionHandler {

    private static int signal = 0;

    public static EventHandler<ActionEvent> hammerInteraction (Wall wall, InventoryDisplay inventory, TextArea infoBox) {
        return _ -> {
            if (wall.getItemProvider().hasItems()) {
                inventory.addItem(wall.getItemProvider().getHammer());

                wall.getItemProvider().getHammerButton().setVisible(false);
                // Update infoBox with a message
                infoBox.appendText("You collected a hammer.\n");
            }
        };
    }

    public static EventHandler<ActionEvent> planksInteraction (Wall wall, InventoryDisplay inventory, TextArea infoBox) {
        return _ -> {
            if (wall.getItemProvider().hasItems()) {
                inventory.addItem(wall.getItemProvider().getPlanks());

                wall.getItemProvider().getPlanksButton().setVisible(false);

                // Update infoBox with a message
                infoBox.appendText("You collected planks.\n");
            }
        };
    }

    public static EventHandler<ActionEvent> doorInteraction (Wall wall, TextArea infoBox) {
        return _ -> {
            if (wall.hasDoor())     // Update infoBox with a message
                infoBox.appendText("You opened the door.\n");
        };
    }


    public static EventHandler<ActionEvent> keyInteraction (Wall wall, String task, KeyProvider keyProvider, InventoryDisplay inventory, TextArea infoBox) {
        return _ -> {
            if (wall.hasKey()) {
                // Get the key color and image path from the KeyProvider
                String keyColor = keyProvider.getKey(task);
                String keyImagePath = keyProvider.getKeyImagePath(keyColor);
                
                if (keyColor != null && keyImagePath != null) {
                    // Create the item with both color and image
                    Item key = new Item(keyColor + " Key", ItemType.KEY, 1, keyImagePath);
                    inventory.addItem(key);
                    // inventory.refreshDisplay();
    
                    // Update infoBox with a message
                    infoBox.appendText("You completed " + task + " and got a " + keyColor + " key!\n");
    
                    // Mark the wall as no longer having the key
                    wall.setKey(false);
                    wall.getKeyButton().setVisible(false);
                } else {
                    infoBox.appendText("Error: Could not retrieve key image.\n");
                }
            }
        };
    }


    public static EventHandler<ActionEvent> moveRightInteraction (Room room, AnchorPane root, TextArea infoBox, Button moveRightButton, Button moveLeftButton, Button quitButton, Button nextLevelButton, Label clockLabel) {
        return _ -> {
            room.moveRight();
            try {
                Pane pane1 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), room.getCurrent().getDoorButton(), moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel, room.getCurrent().getItemProvider().getGroup());
                AnchorPane.setLeftAnchor(pane1, 0.0);
                AnchorPane.setRightAnchor(pane1, 270.0);  
                root.getChildren().add(pane1);
            } catch (FileNotFoundException e) {
                infoBox.appendText("File not found.\n");  
            }
        };
    }

    public static EventHandler<ActionEvent> moveLeftInteraction (Room room, AnchorPane root, TextArea infoBox, Button moveRightButton, Button moveLeftButton, Button quitButton, Button nextLevelButton, Label clockLabel) {
        return _ -> {
            room.moveLeft();
            try {
                Pane pane2 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), room.getCurrent().getDoorButton(), moveLeftButton, moveRightButton, quitButton, nextLevelButton, clockLabel, room.getCurrent().getItemProvider().getGroup());
                AnchorPane.setLeftAnchor(pane2, 0.0);
                AnchorPane.setRightAnchor(pane2, 270.0);  
                root.getChildren().add(pane2);
            } catch (FileNotFoundException e) {
                infoBox.appendText("File not found.\n");  
            }
        };
    }

    public static EventHandler<ActionEvent> nextLevelInteraction(Room room, String taskName, TextArea infoBox, Stage stage, int level) {
        return event -> {
            String requiredKey = room.getKeyProvider().getKey(taskName) + " Key";
            boolean hasKey = room.getInventory().getItems().stream()
                    .anyMatch(item -> item.getName().equals(requiredKey));
    
            if (hasKey) {
                infoBox.appendText("Correct key: " + requiredKey + "\n");
                try {
                    AnchorPane root = (AnchorPane) stage.getScene().getRoot();
                    root.getChildren().clear();
    
                    // Initialize the next level
                    Level nextLevel = new Level(stage, level + 1);
                    root.getChildren().add(nextLevel.getLevel());
                } catch (FileNotFoundException e) {
                    infoBox.appendText("FILE NOT FOUND at Level.java nextLevelButton\n");
                }
            } else {
                infoBox.appendText("You need a " + requiredKey + " key to proceed.\n");
            }
        };
    }

   /* // NEW: Puzzle interaction handler
    public static EventHandler<ActionEvent> puzzleInteraction(Wall wall, TextArea infoBox) {
        return _ -> {
            if (wall.getPuzzle() != null && !wall.getPuzzle().isSolved()) {
                VBox puzzleUI = wall.getPuzzle().createPuzzleUI();
                Stage puzzleStage = new Stage();
                puzzleStage.setScene(new Scene(puzzleUI));
                puzzleStage.show();
                infoBox.appendText("Puzzle activated: " + wall.getPuzzle().hintProperty().get() + "\n");
            } else if (wall.getPuzzle() != null) {
                infoBox.appendText("This puzzle is already solved.\n");
            } else {
                infoBox.appendText("No puzzle associated with this wall.\n");
            }
        };
    }*/

    public static EventHandler<ActionEvent> stairsInteraction (Room room, AnchorPane root, Pane pane, TextArea infoBox, String taskName, Stage stage, int level, InventoryDisplay inventory) {
        return _ -> {
            Pane pane1 = new Pane();
            final ImageView imageView = new ImageView();

            VBox vbox = new VBox(10);
            Button back = new Button("back");
            back.setLayoutX(338);  
            back.setLayoutY(440);
            
            back.setOnAction(_ -> {
                AnchorPane.setLeftAnchor(pane, 0.0);  
                AnchorPane.setRightAnchor(pane, 270.0);
                root.getChildren().remove(pane1);
                root.getChildren().add(pane);
            });

            Button door = new Button("door");
            door.setLayoutX(338);  
            door.setLayoutY(50);
            door.setScaleX(1);
            door.setScaleY(2.8); 
            door.setOpacity(0);
            if (signal==0) {
                door.setVisible(false);
                infoBox.appendText("You cannot make it to the door.\n");
            }

            door.setOnAction(nextLevelInteraction(room, taskName, infoBox, stage, level));

            Button fixStair = new Button("statis");
            fixStair.setLayoutX(338);  
            fixStair.setLayoutY(287);  
            fixStair.setScaleX(3.8);
            fixStair.setScaleY(4); 
            fixStair.setOpacity(0);

            fixStair.setOnAction(_ -> {
                if (inventory.itemExists("Hammer") && inventory.itemExists("Planks")) {
                    infoBox.appendText("you have the item\n");
                    inventory.removeItem("Hammer", 1);
                    inventory.removeItem("Planks", 2);
                    Image image = new Image("resources/Rooms/1/fixedStairs.jpg");
                    imageView.setImage(image);
                    fixStair.setVisible(false);
                    signal = 1;
                    door.setVisible(true);
                    infoBox.appendText("you have fixed the stairs\n");
                }
                else 
                    if (inventory.itemExists("Hammer"))
                        infoBox.appendText("you dont have the neccessary material\n");
                    else if (inventory.itemExists("Planks"))
                        infoBox.appendText("you dont have the neccessary tool\n");
                    else
                        infoBox.appendText("you have neither item to help you.\n");
            });

            try{
                if (signal == 0) {
                    FileInputStream imageInputStream = new FileInputStream("resources/Rooms/1/brokenStairs.jpg");
                    Image image = new Image(imageInputStream);
                    imageView.setImage(image);
                }else {
                    Image image = new Image("resources/Rooms/1/fixedStairs.jpg");
                    imageView.setImage(image);
                    fixStair.setVisible(false);
                }
            }catch(FileNotFoundException e){
            System.out.println("FILE NOT FOUND at WALL");
            }

            // vbox.getChildren().addAll(back, door, fixStair);
            pane1.getChildren().addAll(imageView, back, door, fixStair);
            AnchorPane.setLeftAnchor(pane1, 0.0);  
            AnchorPane.setRightAnchor(pane1, 270.0);
            root.getChildren().add(pane1);
        };
    }

}