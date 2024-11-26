import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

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

    // Constructor 
    public Room(int level, String taskName, TextArea infoBox, InventoryDisplay inventory) {
        this.infoBox = infoBox;
        this.inventory = inventory; 
        // this.inventoryDisplay = inventoryDisplay;
        // this.testInventory = testInventory;
    
    
        // Initialize other components, such as KeyProvider, walls, etc.
        keyProvider = new KeyProvider();

        // Initialize walls with wall1 having the key
        this.wall1 = new Wall("wall1", true, false, level); 
        this.wall2 = new Wall("wall2", false, false, level);
        this.wall3 = new Wall("wall3", false, false, level);
        this.wall4 = new Wall("wall4", false, false, level);
        this.wallS = new Wall("wallS", false, true, level);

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
            "resources/Rooms/" + level + "/wall1.jpg", 
            "resources/Rooms/" + level + "/wall2.jpg",
            "resources/Rooms/" + level + "/wall3.jpg",
            "resources/Rooms/" + level + "/wall4.jpg"
        );

        wallS.setImagePath("resources/Rooms/" + level + "/wallS.jpg");

        // Set up key and other interactions
        setupKeyInteraction(wall1, taskName);
        setupDoorInteraction(wallS);
        setupRoomSpecificInteractions(level);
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

    // Dynamically set up room-specific items and interactions
    private void setupRoomSpecificInteractions(int level) {
        switch (level) {
            case 1:
                setupHammerInteraction(wall3, level);
                setupPlanksInteraction(wall2, level);
                setupStairsInteraction(wall1, level);
                break;

            case 2:
            case 3:
                System.out.println("Room " + level + " loaded without specific interactions.");
                break;

            default:
                System.out.println("No interactions defined for Room " + level);
                break;
        }
    }

    // Set up the Hammer interaction for a specific wall
    private void setupHammerInteraction(Wall wall, int level) {
        wall.getItemProvider().addButtonSet(wall.getName(), level);
        Button hammerButton = wall.getItemProvider().getHammerButton();
        if (hammerButton != null) {
            hammerButton.setOnAction(ActionHandler.hammerInteraction(wall, inventory, infoBox));
        }
    }

    // Set up the Planks interaction for a specific wall
    private void setupPlanksInteraction(Wall wall, int level) {
        wall.getItemProvider().addButtonSet(wall.getName(), level);
        Button planksButton = wall.getItemProvider().getPlanksButton();
        if (planksButton != null) {
            planksButton.setOnAction(ActionHandler.planksInteraction(wall, inventory, infoBox));
        }
    }

    private void setupStairsInteraction(Wall wall, int level) {
        wall.getItemProvider().addButtonSet(wall.getName(), level);
        Button stairsButton = wall.getItemProvider().getStairButton();
        if (stairsButton != null) {
            stairsButton.setOnAction(e -> infoBox.appendText("You interacted with the stairs.\n"));
        }
    }

    /*// NEW: Method to assign puzzles to walls
    public void setupPuzzle(Wall wall, Puzzle puzzle) {
        wall.setPuzzle(puzzle);
        Button puzzleButton = new Button("Solve Puzzle");
        puzzleButton.setLayoutX(300);
        puzzleButton.setLayoutY(300);
        puzzleButton.setOnAction(_ -> {
            if (!puzzle.isSolved()) {
                VBox puzzleUI = puzzle.createPuzzleUI();
                infoBox.appendText("Puzzle activated: " + puzzle.hintProperty().get() + "\n");
                Stage puzzleStage = new Stage();
                puzzleStage.setScene(new Scene(puzzleUI));
                puzzleStage.show();
            } else {
                infoBox.appendText("This puzzle is already solved.\n");
            }
        });
        wall.getItemProvider().getGroup().getChildren().add(puzzleButton);
    }

    // Example of setting up puzzles in level 1
    public void setupLevelPuzzles() {
        setupPuzzle(wall1, new SimplePuzzle("What is 2 + 2?", "4"));
    }
*/

    
    
    
} // end of class
