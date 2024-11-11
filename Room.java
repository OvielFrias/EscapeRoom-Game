import javafx.scene.control.TextArea;

public class Room {
    // A room has 4 walls
    private Wall wall1;
    private Wall wall2;
    private Wall wall3;
    private Wall wall4;
    private Wall wallS;

    private KeyProvider keyProvider;
    private InventoryDisplay inventory;

    // Used to keep track of the current wall
    private Wall current;

    // TextArea to display information
    private TextArea infoBox;

    // Constructor (roomNumber, taskName, infoBox, and inventoryDisplay are now passed)
    public Room(int roomNumber, String taskName, TextArea infoBox, InventoryDisplay inventory) {
        this.infoBox = infoBox;
        this.inventory = inventory; 
        // this.inventoryDisplay = inventoryDisplay;
        // this.testInventory = testInventory;
    
    
        // Initialize other components, such as KeyProvider, walls, etc.
        keyProvider = new KeyProvider();

        // Initialize walls with wall1 having the key
        this.wall1 = new Wall("wall1", true, true); 
        this.wall2 = new Wall("wall2", false, false);
        this.wall3 = new Wall("wall3", false, false);
        this.wall4 = new Wall("wall4", false, false);
        this.wallS = new Wall("wallS", false, true);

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

        wallS.setImagePath("resources/Rooms/" + roomNumber + "/wallS.jpg");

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

    public void moveSpecialWall() {
        current.setNext(wallS);
        current.getNext();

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
    public InventoryDisplay getInventory() {
        return this.inventory;
    }

    public TextArea getInfoBox() {
        return this.infoBox;
    }

    // public InventoryDisplay getInventoryDisplay() {
    //     return this.inventoryDisplay;
    // }

    // Set up the key interaction for a specific wall and task
    private void setupKeyInteraction(Wall wall, String task) {
        wall.getKeyButton().setOnAction(ActionHandler.keyInteraction(wall, task, keyProvider, inventory, infoBox));
    }

    // Set up the Door interaction for a specific wall
    private void setupDoorInteraction(Wall wall) {
        wall.getDoorButton().setOnAction(ActionHandler.doorInteraction(wall, infoBox));
    }
    
    // Set up the Hammer interaction for a specific wall
    private void setupHammerInteraction(Wall wall) {
        wall.getItemProvider().getHammerButton().setOnAction(ActionHandler.hammerInteraction(wall, inventory, infoBox));
    }

    // Set up the Planks interaction for a specific wall
    private void setupPlanksInteraction(Wall wall) {
        wall.getItemProvider().getPlanksButton().setOnAction(ActionHandler.planksInteraction(wall, inventory, infoBox));
    }

} // end of class
