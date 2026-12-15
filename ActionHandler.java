import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

/**
 * Builds the click handlers used around the rooms.
 */
public class ActionHandler {

    /** Picks up an item: adds it to the inventory and removes it from the wall. */
    public static EventHandler<ActionEvent> pickupInteraction(Level level, Item item, String message) {
        return e -> {
            if (level.getInventory().addItem(item)) {
                Node source = (Node) e.getSource();
                if (source.getParent() instanceof Group group) {
                    group.getChildren().remove(source);
                } else {
                    source.setVisible(false);
                }
                level.say(message);
            }
        };
    }

    /** A door that needs a particular key. Opening it finishes the level. */
    public static EventHandler<ActionEvent> doorInteraction(Level level, String requiredKey) {
        return e -> {
            if (level.getInventory().itemExists(requiredKey)) {
                level.say("The " + requiredKey + " fits. The door creaks open!");
                level.complete();
            } else {
                level.say("The door is locked. It needs a key.");
            }
        };
    }

    public static EventHandler<ActionEvent> moveRightInteraction(Room room, Level level) {
        return e -> {
            room.moveRight();
            level.showWall(room.getCurrent());
        };
    }

    public static EventHandler<ActionEvent> moveLeftInteraction(Room room, Level level) {
        return e -> {
            room.moveLeft();
            level.showWall(room.getCurrent());
        };
    }

    /** Room 1: the close-up of the broken staircase with the door at the top. */
    public static EventHandler<ActionEvent> stairsInteraction(Room room, Level level) {
        return e -> {
            ImageView imageView = new ImageView(Assets.image(
                room.isStairsFixed() ? "Rooms/1/fixedStairs.jpg" : "Rooms/1/brokenStairs.jpg"));
            Wall closeUp = new Wall("stairs", 1);

            Button door = closeUp.addHotspot("stairsDoor", 310, 0, 110, 140, "Door at the top of the stairs",
                doorEvent -> {
                    if (!room.isStairsFixed()) {
                        level.say("You cannot make it to the door. The stairs are broken.");
                    } else {
                        doorInteraction(level, level.getKeyProvider().keyName(1)).handle(doorEvent);
                    }
                });
            door.setVisible(true);

            Button fixStair = closeUp.addHotspot("fixStairs", 240, 230, 250, 160, "Broken steps", null);
            fixStair.setVisible(!room.isStairsFixed());
            fixStair.setOnAction(fixEvent -> {
                InventoryDisplay inventory = level.getInventory();
                if (inventory.itemExists("Hammer") && inventory.itemExists("Planks")) {
                    inventory.removeItem("Hammer", 1);
                    inventory.removeItem("Planks", 2);
                    room.setStairsFixed(true);
                    imageView.setImage(Assets.image("Rooms/1/fixedStairs.jpg"));
                    fixStair.setVisible(false);
                    level.say("You have fixed the stairs. Now you can reach the door.");
                } else if (inventory.itemExists("Hammer")) {
                    level.say("You don't have the necessary material.");
                } else if (inventory.itemExists("Planks")) {
                    level.say("You don't have the necessary tool.");
                } else {
                    level.say("The steps are broken. You have nothing to fix them with.");
                }
            });

            if (!room.isStairsFixed()) {
                level.say("The staircase is broken. There's a door at the top, but you can't reach it.");
            }
            level.showCloseUp(imageView, closeUp.getOverlay());
        };
    }
}
