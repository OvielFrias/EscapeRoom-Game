import javafx.scene.image.Image;
import javafx.scene.control.TextArea;

public class Item {
    private String name;
    private ItemType type;
    private int quantity;
    private Image icon;
    private Image sprite;
    private String description;

    /**
     * @param imagePath path inside the resources folder, e.g. "Items/key.png"
     */
    public Item(String name, ItemType type, int quantity, String imagePath) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.sprite = (imagePath != null) ? Assets.image(stripResourcesPrefix(imagePath)) : null;
    }

    public Item(String name, ItemType type, int quantity, Image icon) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.icon = icon;
        this.sprite = icon;
    }

    // Older code passed paths like "/resources/Items/key.png"
    private static String stripResourcesPrefix(String path) {
        String p = path.startsWith("/") ? path.substring(1) : path;
        return p.startsWith("resources/") ? p.substring("resources/".length()) : p;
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

    public String getDescription() {
        return description;
    }

    public Item withDescription(String description) {
        this.description = description;
        return this;
    }

    // Describes the item when the player clicks it in the inventory
    public void action(TextArea infoBox) {
        if (description != null) {
            infoBox.appendText(description + "\n");
            return;
        }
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
