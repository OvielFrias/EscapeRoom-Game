import javafx.scene.control.Button;
import javafx.scene.control.TextArea;

public class Room {
    // A room has 4 walls
    private Wall wall1;
    private Wall wall2;
    private Wall wall3;
    private Wall wall4;

    private Inventory inventory;
    private KeyProvider keyProvider;
    private InventoryDisplay inventoryDisplay;

    // Used to keep track of the current wall
    private Wall current;

    // TextArea to display information
    private TextArea infoBox;

    // Constructor (roomNumber, taskName, infoBox, and inventoryDisplay are now passed)
    public Room(int roomNumber, String taskName, TextArea infoBox, Inventory inventory, InventoryDisplay inventoryDisplay) {
        this.infoBox = infoBox;
        this.inventory = inventory; 
        this.inventoryDisplay = inventoryDisplay;
    
        // Initialize other components, such as KeyProvider, walls, etc.
        keyProvider = new KeyProvider();

        // Initialize walls with wall1 having the key
        this.wall1 = new Wall("wall1", true, true); 
        this.wall2 = new Wall("wall2", false, false);
        this.wall3 = new Wall("wall3", false, false);
        this.wall4 = new Wall("wall4", false, false);

        // Set the current starting wall to wall1
        this.current = this.wall1;

        // Connect the walls as a doubly-linked cyclic list
        this.wall1.setPrev(this.wall4);
        this.wall1.setNext(this.wall2);
        this.wall2.setPrev(this.wall1);
        this.wall2.setNext(this.wall3);
        this.wall3.setPrev(this.wall2);
        this.wall3.setNext(this.wall4);
        this.wall4.setPrev(this.wall3);
        this.wall4.setNext(this.wall1);

        // Set room wall images based on the room number
        this.setRoomWallImages(
            "resources/Rooms/" + roomNumber + "/wall1.jpg", 
            "resources/Rooms/" + roomNumber + "/wall2.jpg",
            "resources/Rooms/" + roomNumber + "/wall3.jpg",
            "resources/Rooms/" + roomNumber + "/wall4.jpg"
        );

        // Set up key and other interactions
        setupKeyInteraction(wall1, taskName);
        setupDoorInteraction(wall1);
        setupHammerInteraction(wall3);
        setupPlanksInteraction(wall2);
    }

    // Getter for the current wall
    public Wall getCurrent() {
        return this.current;
    }

    // Move to the right wall (next)
    public void moveRight() {
        current = current.getNext();
    }

    // Move to the left wall (previous)
    public void moveLeft() {
        current = current.getPrev();
    }

    // Getter for the current wall's image path
    public String getCurrentImagePath() {
        return this.current.getImagePath();
    }

    // Set images for the walls
    public void setRoomWallImages(String wallImage1, String wallImage2, String wallImage3, String wallImage4) {
        wall1.setImagePath(wallImage1);
        wall2.setImagePath(wallImage2);
        wall3.setImagePath(wallImage3);
        wall4.setImagePath(wallImage4);
    }

    // Getter for KeyProvider
    public KeyProvider getKeyProvider() {
        return this.keyProvider;
    }

    // Getter for Inventory
    public Inventory getInventory() {
        return this.inventory;
    }

    public InventoryDisplay getInventoryDisplay() {
        return this.inventoryDisplay;
    }

    // Set up the key interaction for a specific wall and task
    private void setupKeyInteraction(Wall wall, String task) {
        wall.getKeyButton().setOnAction(e -> {
            if (wall.hasKey()) {
                // Get the key color and image path from the KeyProvider
                String keyColor = keyProvider.getKey(task);
                String keyImagePath = keyProvider.getKeyImagePath(keyColor);
                
                if (keyColor != null && keyImagePath != null) {
                    // Create the item with both color and image
                    Item key = new Item(keyColor + " Key", ItemType.KEY, 1, keyImagePath);
                    inventory.addItem(key);
    
                    // Update the inventory display
                    if (inventoryDisplay != null) {
                        inventoryDisplay.updateInventory(inventory);
                    } else {
                        System.out.println("Error: inventoryDisplay is null");
                    }
    
                    // Update infoBox with a message
                    infoBox.appendText("You completed " + task + " and got a " + keyColor + " key!\n");
    
                    // Mark the wall as no longer having the key
                    wall.setKey(false);
                    wall.getKeyButton().setVisible(false);
                } else {
                    infoBox.appendText("Error: Could not retrieve key image.\n");
                }
            }
        });
    }
       

    // Set up the Door interaction for a specific wall
    private void setupDoorInteraction(Wall wall) {
        wall.getDoorButton().setOnAction(e -> {
            if (wall.hasDoor()) {
                // Update infoBox with a message
                infoBox.appendText("You opened the door.\n");
            }
        });
    }
    
    // Set up the Hammer interaction for a specific wall
    private void setupHammerInteraction(Wall wall) {
        Button hammerButton = wall.getItemProvider().getHammerButton();
        hammerButton.setOnAction(e -> {
            if (wall.getItemProvider().hasItems()) {
                inventory.addItem(wall.getItemProvider().getHammer());
                
                // Update the inventory display
                if (inventoryDisplay != null) {
                    inventoryDisplay.updateInventory(inventory);
                } else {
                    System.out.println("Error: inventoryDisplay is null");
                }
                
                hammerButton.setVisible(false);

                // Update infoBox with a message
                infoBox.appendText("You collected a hammer.\n");
            }
        });
    }

    // Set up the Planks interaction for a specific wall
    private void setupPlanksInteraction(Wall wall) {
        Button planksButton = wall.getItemProvider().getPlanksButton();
        planksButton.setOnAction(e -> {
            if (wall.getItemProvider().hasItems()) {
                inventory.addItem(wall.getItemProvider().getPlanks());

                // Update the inventory display
                if (inventoryDisplay != null) {
                    inventoryDisplay.updateInventory(inventory);
                } else {
                    System.out.println("Error: inventoryDisplay is null");
                }
                
                planksButton.setVisible(false);

                // Update infoBox with a message
                infoBox.appendText("You collected planks.\n");
            }
        });
    }
} // end of class
