import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class ActionHandler {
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


    public static EventHandler<ActionEvent> moveRightInteraction (Room room, AnchorPane root, TextArea infoBox, Button moveRightButton, Button moveLeftButton, Button quitButton, Button nextLevelButton, Label clockLabel, Label remainingTimeLabel) {
        return _ -> {
            room.moveRight();
            try {
                Pane pane1 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), room.getCurrent().getDoorButton(), moveRightButton, moveLeftButton, quitButton, nextLevelButton, clockLabel, remainingTimeLabel, room.getCurrent().getItemProvider().getGridPane());
                AnchorPane.setLeftAnchor(pane1, 0.0);
                AnchorPane.setRightAnchor(pane1, 270.0);  
                root.getChildren().add(pane1);
            } catch (FileNotFoundException e) {
                infoBox.appendText("File not found.\n");  
            }
        };
    }

    public static EventHandler<ActionEvent> moveLeftInteraction (Room room, AnchorPane root, TextArea infoBox, Button moveRightButton, Button moveLeftButton, Button quitButton, Button nextLevelButton, Label clockLabel, Label remainingTimeLabel) {
        return _ -> {
            room.moveLeft();
            try {
                Pane pane2 = new Pane(room.getCurrent().createImageView(), room.getCurrent().getKeyButton(), room.getCurrent().getDoorButton(), moveLeftButton, moveRightButton, quitButton, nextLevelButton, clockLabel, remainingTimeLabel, room.getCurrent().getItemProvider().getGridPane());
                AnchorPane.setLeftAnchor(pane2, 0.0);
                AnchorPane.setRightAnchor(pane2, 270.0);  
                root.getChildren().add(pane2);
            } catch (FileNotFoundException e) {
                infoBox.appendText("File not found.\n");  
            }
        };
    }

    public static EventHandler<ActionEvent> nextLevelInteraction (Room room, String taskName, TextArea infoBox, Stage stage, int level) {
        return _ -> {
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
        };
    }


    public static EventHandler<ActionEvent> stairsInteraction (Room room, AnchorPane root, Pane pane) {
        return _ -> {
            Pane pane1 = new Pane();
            ImageView imageView = new ImageView();
            try{
            FileInputStream imageInputStream = new FileInputStream("resources/Rooms/1/wallS.jpg");
            Image image = new Image(imageInputStream);
            imageView = new ImageView(image);
            }catch(FileNotFoundException e){
            System.out.println("FILE NOT FOUND at WALL");
            }
            Button back = new Button("back");
            back.setOnAction(_ -> {
                AnchorPane.setLeftAnchor(pane, 0.0);  
                AnchorPane.setRightAnchor(pane, 270.0);
                root.getChildren().remove(pane1);
                root.getChildren().add(pane);
            });
            pane1.getChildren().addAll(imageView, back);
            AnchorPane.setLeftAnchor(pane1, 0.0);  
            AnchorPane.setRightAnchor(pane1, 270.0);
            root.getChildren().add(pane1);
        };
    }

}