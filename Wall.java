import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * One side of a room. Walls are linked in a circle so the player can turn
 * left and right. Each wall has a picture and a layer of clickable things.
 */
public class Wall {
    private String imagePath;
    private int height;
    private int width;
    private Wall next;
    private Wall prev;
    private Image image;
    private String wallName;
    private int roomNumber;
    private final Group overlay = new Group();

    public Wall()
    {
        this.imagePath = "Placeholder";
        this.height = 480;
        this.width = 720;
    } // end constructor

    public Wall(String name, int roomNumber) {
        this();
        this.wallName = name;
        this.roomNumber = roomNumber;
    }

    /** Creates a fresh ImageView of this wall's picture (the image itself is loaded once). */
    public ImageView createImageView()
    {
        if (image == null) {
            image = Assets.image(imagePath);
        }
        ImageView view = new ImageView(image);
        view.setFitWidth(width);
        view.setFitHeight(height);
        return view;
    }

    /**
     * Adds an invisible clickable area over part of the wall picture.
     * It shows an outline and a tooltip when the mouse is over it.
     */
    public Button addHotspot(String id, double x, double y, double w, double h, String tooltip,
                             EventHandler<ActionEvent> action) {
        Button hotspot = new Button();
        hotspot.setId(id);
        hotspot.getStyleClass().add("hotspot");
        hotspot.setLayoutX(x);
        hotspot.setLayoutY(y);
        hotspot.setPrefSize(w, h);
        hotspot.setMinSize(w, h);
        hotspot.setMaxSize(w, h);
        hotspot.setCursor(Cursor.HAND);
        if (tooltip != null) {
            hotspot.setTooltip(new Tooltip(tooltip));
        }
        hotspot.setOnAction(action);
        overlay.getChildren().add(hotspot);
        return hotspot;
    }

    /** Adds a picture of an item the player can click to pick up. */
    public Button addPickup(String id, String spritePath, double x, double y, double scale,
                            EventHandler<ActionEvent> action) {
        Button pickup = new Button();
        pickup.setId(id);
        pickup.getStyleClass().add("pickup");
        Image sprite = Assets.image(spritePath);
        if (sprite != null) {
            pickup.setGraphic(new ImageView(sprite));
        } else {
            pickup.setText(id);
        }
        pickup.setLayoutX(x);
        pickup.setLayoutY(y);
        pickup.setScaleX(scale);
        pickup.setScaleY(scale);
        pickup.setCursor(Cursor.HAND);
        pickup.setOnAction(action);
        overlay.getChildren().add(pickup);
        return pickup;
    }

    /** Like addPickup, but draws the sprite at a fixed size in pixels. */
    public Button addPickupSized(String id, String spritePath, double x, double y, double size,
                                 EventHandler<ActionEvent> action) {
        Button pickup = addPickup(id, spritePath, x, y, 1.0, action);
        if (pickup.getGraphic() instanceof ImageView view) {
            view.setFitWidth(size);
            view.setFitHeight(size);
            view.setPreserveRatio(true);
        }
        return pickup;
    }

    public Group getOverlay() {
        return overlay;
    }

    // Getters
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

    public int getRoomNumber()
    {
        return this.roomNumber;
    }

    // Setters
    public void setImagePath(String newPath)
    {
        this.imagePath = newPath;
        this.image = null;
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
}
