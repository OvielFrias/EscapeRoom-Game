import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.TextArea;

public class Inventory {
    private List<Item> items;  // List to hold items
    private int capacity;       // Maximum number of items
    public Object item;
    private TextArea infoBox;

    public Inventory(int capacity, TextArea infoBox) {
        this.capacity = capacity;
        this.items = new ArrayList<>(capacity);  // Initialize the list with the specified capacity
        this.infoBox = infoBox;
    }

    // Method to add an item to the inventory
    public boolean addItem(Item item) {
        // Check if the item already exists, and update the quantity
        // (this works even when the inventory is full, since no new slot is used)
        for (Item existingItem : items) {
            if (existingItem.getName().equals(item.getName())) {
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                infoBox.appendText(item.getName() + " quantity updated to " + existingItem.getQuantity() + ".\n");
                return true;  // Item already exists, updated quantity
            }
        }
        if (items.size() < capacity) {
            // If the item does not exist, add it to the inventory
            items.add(item);
            infoBox.appendText(item.getName() + " added to inventory.\n");
            return true;
        } else {
            infoBox.appendText("Inventory is full! Cannot add " + item.getName() + ".\n");
            return false;  // Inventory full
        }
    }

    // Method to remove an item from the inventory
    public boolean removeItem(String itemName, int quantity) {
        for (Item item : items) {
            if (item.getName().equals(itemName)) {
                if (item.getQuantity() >= quantity) {
                    item.setQuantity(item.getQuantity() - quantity);
                    if (item.getQuantity() == 0) {
                        items.remove(item);  // Remove item if quantity is zero
                    }
                    infoBox.appendText(quantity + " " + itemName + " removed from inventory.\n");
                    return true;  // Successfully removed item
                } else {
                    infoBox.appendText("Not enough quantity of " + itemName + " to remove.\n");
                    return false;  // Not enough quantity
                }
            }
        }
        infoBox.appendText(itemName + " not found in inventory.\n");
        return false;  // Item not found
    }

    // Method to display all items in the inventory
    public void displayItems() {
        if (items.isEmpty()) {
            infoBox.appendText("Your inventory is empty.\n");
        } else {
            infoBox.appendText("Inventory:\n");
            for (Item item : items) {
                infoBox.appendText(item.getName() + " - Quantity: " + item.getQuantity() + "\n");
            }
        }
    }


    public boolean itemExists(String name) {
        for (Item item : items) {
            if (item.getName().equals(name))
                return true;
        }
        return false;
    }


    // Optional: Getter for items
    public List<Item> getItems() {
        return items;
    }
}
