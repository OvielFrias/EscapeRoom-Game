
public class Room {
    // A room has 4 walls
    private Wall wall1;
    private Wall wall2;
    private Wall wall3;
    private Wall wall4;

    private Inventory inventory;  
    private KeyProvider keyProvider;  

    // Used to keep track of the current wall
    private Wall current;

<<<<<<< HEAD
    // Constructor (roomNumber and taskName are now passed)
    public Room(int roomNumber, String taskName) {
        // Initialize the inventory with a capacity of 10
        inventory = new Inventory(10);

        // Initialize the key provider
        keyProvider = new KeyProvider();

        // Initialize walls with wall1 having the key
        this.wall1 = new Wall(true); 
        this.wall2 = new Wall(false);
        this.wall3 = new Wall(false);
        this.wall4 = new Wall(false);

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

        // Set up key interaction for the wall based on the taskName
        setupKeyInteraction(wall1, taskName); 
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
=======
    // constructor
    public Room(int roomNumber)
    {
        this.current = new Wall();
        this.wall1 = new Wall();
        this.wall2 = new Wall();
        this.wall3 = new Wall();
        this.wall4 = new Wall();
        // set the current starting wall to wall1
        this.current = this.wall1;
        // connect the walls as doubly-linked cyclic list
        this.wall1.setPrev(this.wall4);
        this.wall1.setNext(this.wall2);
        this.wall2.setPrev(this.wall1);
        wall2.setNext(wall3);
        wall3.setPrev(wall2);
        wall3.setNext(wall4);
        wall4.setPrev(wall3);
        wall4.setNext(wall1);

        this.setRoomWallImages("resources/Rooms/"+roomNumber+"/wall1.jpg", 
                            "resources/Rooms/"+roomNumber+"/wall2.jpg",
                            "resources/Rooms/"+roomNumber+"/wall3.jpg",
                            "resources/Rooms/"+roomNumber+"/wall4.jpg");

        
    } // end constructor

    public Wall getCurrent()
    {
        return this.current;
    }

    public void moveRight()
    {
        current = current.getNext();
    }

    public String getCurrentImagePath()
    {
        return this.current.getImagePath();
    }

    public void moveLeft()
    {
>>>>>>> main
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

    // Set up the key interaction for a specific wall and task
    private void setupKeyInteraction(Wall wall, String task) {
        // Add key button interaction
        wall.getKeyButton().setOnAction(e -> {
            if (wall.hasKey()) {
                // Get the key color from the KeyProvider
                String keyColor = keyProvider.getKey(task);
    
                // Add the key to the inventory
                Item key = new Item(keyColor, ItemType.KEY, 1);
                inventory.addItem(key);
    
                // Mark the wall as no longer having the key
                wall.setKey(false);
    
                // Hide the key button after the key is taken
                wall.getKeyButton().setVisible(false);
    
                // Move the task completion message here
                System.out.println("You completed " + task + " and got a " + keyColor + " key!");
            }
        });
    }    
    
} // end of class

