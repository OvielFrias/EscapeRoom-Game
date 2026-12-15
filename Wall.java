import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
// import javafx.scene.Node;

public class Wall {
    private String imagePath;
    private int height;
    private int width;
    private Wall next;
    private Wall prev;
    private ImageView imageView;
    private Button keyButton;  
    private boolean hasKey;
    private boolean hasDoor;
    private Button doorButton;
    private ItemProvider itemProvider;
    private String wallName;
    private int roomNumber;
    private String name;
    private Puzzle puzzle;

    public Wall()
    {
        this.imagePath = "Placeholder";
        this.height = 480;
        this.width = 720;
    } // end constructor

    /*Constructor to initialize puzzle
    public Wall(String name, boolean hasKey, boolean hasDoor, int roomNumber, Puzzle puzzle) {
        this.name = name;
        this.hasKey = hasKey;
        this.hasDoor = hasDoor;
        this.roomNumber = roomNumber;
        this.keyButton = new Button("Pick up key");
        this.keyButton.setVisible(hasKey);

        this.doorButton = new Button();
        this.doorButton.setVisible(hasDoor());
        this.doorButton.setLayoutX(193);
        this.doorButton.setLayoutY(210);
        this.doorButton.setPrefWidth(65);
        this.doorButton.setPrefHeight(230);
        this.doorButton.setOpacity(0);

        this.itemProvider = new ItemProvider();
        this.itemProvider.addButtonSet(name, roomNumber);

        this.wallName = name;
        this.puzzle = puzzle; // Assign puzzle
    }

    // Getter and Setter for Puzzle
    public Puzzle getPuzzle() {
        return puzzle;
    }

    public void setPuzzle(Puzzle puzzle) {
        this.puzzle = puzzle;
    }*/

    public ImageView createImageView() throws FileNotFoundException
    {
        try{
            FileInputStream imageInputStream = new FileInputStream(this.imagePath);
            Image image = new Image(imageInputStream);
            ImageView imageView = new ImageView(image);
            return imageView;
        }catch(FileNotFoundException e){
            System.out.println("FILE NOT FOUND at WALL");
            return null;
        }
        
    }

    // Only visible if this wall has a key
    public Wall(boolean hasKey) {
        this.hasKey = hasKey;
        this.keyButton = new Button("Pick up key");
        this.keyButton.setVisible(hasKey);  
    }

    public Wall(boolean hasKey, boolean hasDoor) {
        this.hasKey = hasKey;
        this.keyButton = new Button("Pick up key");
        this.keyButton.setVisible(hasKey);  

        this.hasDoor = hasDoor;
        this.doorButton = new Button();
        this.doorButton.setVisible(hasDoor());  
        this.doorButton.setLayoutX(193);  
        this.doorButton.setLayoutY(210);
        this.doorButton.setPrefWidth(65);
        this.doorButton.setPrefHeight(230);
        this.doorButton.setOpacity(0);

        this.doorButton.setVisible(hasDoor);  
    }

    public Wall(String name, boolean hasKey, boolean hasDoor, int roomNumber) {
        this.name = name;
        this.hasKey = hasKey;
        this.hasDoor = hasDoor;
        this.roomNumber = roomNumber;
        this.keyButton = new Button("Pick up key");
        this.keyButton.setVisible(hasKey);  

        this.hasDoor = hasDoor;
        this.doorButton = new Button();
        this.doorButton.setVisible(hasDoor());  
        this.doorButton.setLayoutX(193);  
        this.doorButton.setLayoutY(210);
        this.doorButton.setPrefWidth(65);
        this.doorButton.setPrefHeight(230);
        this.doorButton.setOpacity(0);

        this.doorButton.setVisible(hasDoor);  

        itemProvider = new ItemProvider();
        itemProvider.addButtonSet(name, roomNumber);


        this.wallName = name;

    }

    // gets key
    public Button getKeyButton() {
        return keyButton;
    }

    // if has key
    public boolean hasKey() {
        return hasKey;
    }

    // makes key visible
    public void setKey(boolean hasKey) {
        this.hasKey = hasKey;
        keyButton.setVisible(hasKey);
    }

    // gets key
    public Button getDoorButton() {
        return doorButton;
    }

    // if has key
    public boolean hasDoor() {
        return hasDoor;
    }

    // makes key visible
    public void setDoor(boolean hasDoor) {
        this.hasDoor = hasDoor;
        doorButton.setVisible(hasDoor);
    }

    // Getters
    public ImageView getImageview()
    {
        return this.imageView;
    }

    public String getImagePath()
    {
        return this.imagePath;
    }

    public int getHeight()
    {
        return this.height;
    }

    public int getWidth()
    {
        return this.width;
    }


    public Wall getNext()
    {
        return this.next;
    }

    public Wall getPrev() 
    {
        return this.prev;
    }

    public String getName()
    {
        return this.wallName;
    }


    // Setters
    public void setImagePath(String newPath)
    {
        this.imagePath = newPath;
    }

    public void setHeight(int newHeight)
    {
        this.height = newHeight;
    }

    public void setWidth(int newWidth)
    {
        this.width = newWidth;
    }


    public void setNext(Wall nextWall)
    {
        this.next = nextWall;
    }

    public void setPrev(Wall prevWall)
    {
        this.prev = prevWall;
    }


    public ItemProvider getItemProvider() {
        return this.itemProvider;
    }
}
