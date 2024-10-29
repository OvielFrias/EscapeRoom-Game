import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Item> items;  // List to hold items
    private int capacity;       // Maximum number of items
    public Object item;

    public Inventory(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>(capacity);  // Initialize the list with the specified capacity
    }

    // Method to add an item to the inventory
    public boolean addItem(Item item) {
        if (items.size() < capacity) {
            // Check if the item already exists, and update the quantity
            for (Item existingItem : items) {
                if (existingItem.getName().equals(item.getName())) {
                    existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                    return true;  // Item already exists, updated quantity
                }
            }
            // If the item does not exist, add it to the inventory
            items.add(item);
            return true;
        } else {
            System.out.println("Inventory is full! Cannot add " + item.getName());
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
                    return true;  // Successfully removed item
                } else {
                    System.out.println("Not enough quantity of " + itemName + " to remove.");
                    return false;  // Not enough quantity
                }
            }
        }
        System.out.println(itemName + " not found in inventory.");
        return false;  // Item not found
    }

    // Method to display all items in the inventory
    public void displayItems() {
        if (items.isEmpty()) {
            System.out.println("Your inventory is empty.");
        } else {
            System.out.println("Inventory:");
            for (Item item : items) {
                System.out.println(item);
            }
        }
    }

    // Optional: Getter for items
    public List<Item> getItems() {
        return items;
    }
}
