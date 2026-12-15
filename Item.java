import javafx.scene.image.Image;
import javafx.scene.control.TextArea;

public class Item {
    private String name;
    private ItemType type;
    private int quantity;
    private Image icon;
    private Image sprite;

    public Item(String name, ItemType type, int quantity, String imagePath) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.sprite = (imagePath != null) ? new Image(getClass().getResourceAsStream(imagePath)) : null;
    }

    public Item(String name, ItemType type, int quantity, Image icon) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public ItemType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setType(ItemType type) {
        this.type = type;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Image getIcon() {
        return icon;
    }

    public Image getSprite() {
        return sprite;
    }

    public void setIcon(Image icon) {
        this.icon = icon;
    }

    // Example of an action method for special interactions
    public void action(TextArea infoBox) {
        switch(type) {
            case KEY:
                infoBox.appendText("This key unlocks a door or chest.\n");
                break;
            case FLASHLIGHT:
                infoBox.appendText("You use the flashlight to light up the room.\n");
                break;
            case PUZZLE_ITEM:
                infoBox.appendText("This item is part of a puzzle.\n");
                break;
            case TOOL:
                infoBox.appendText("This tool is used to fix something.\n");
                break;
            default:
                infoBox.appendText("This item has no special use.\n");
        }
    }

    @Override
    public String toString() {
        return quantity + " x " + name + " (" + type + ")";
    }
}
