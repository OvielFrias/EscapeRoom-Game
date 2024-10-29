import javafx.scene.image.Image;

public class Item {
    private String name;
    private ItemType type;
    private int quantity;
    private Image icon;

    public Item(String name, ItemType type, int quantity) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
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

    public void setIcon(Image icon) {
        this.icon = icon;
    }

    // Example of an action method for special interactions
    public void action() {
        switch(type) {
            case KEY:
                System.out.println("This key unlocks a door or chest.");
                break;
            case FLASHLIGHT:
                System.out.println("You use the flashlight to light up the room.");
                break;
            case PUZZLE_ITEM:
                System.out.println("This item is part of a puzzle.");
                break;
            case TOOL:
                System.out.println("This tool is used to fix something.");
                break;
            default:
                System.out.println("This item has no special use.");
        }
    }

    @Override
    public String toString() {
        return quantity + " x " + name + " (" + type + ")";
    }
}
