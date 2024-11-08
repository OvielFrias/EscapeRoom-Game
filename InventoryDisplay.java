import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;

public class InventoryDisplay {
    private Inventory inventory;
    private VBox inventoryBox;
    private Label title;
    private VBox itemsBox; // Separate VBox for items

    public InventoryDisplay(Inventory inventory) {
        this.inventory = inventory;

        // Main container with title and items
        this.inventoryBox = new VBox(5);
        this.inventoryBox.setPadding(new Insets(10, 10, 10, 10));

        // Title setup
        this.title = new Label("Inventory");
        HBox titleBox = new HBox(title);
        titleBox.setPadding(new Insets(0, 0, 5, 0));

        // Items container
        this.itemsBox = new VBox(5);
        this.inventoryBox.getChildren().addAll(titleBox, itemsBox);

        refreshDisplay();
    }

    public VBox getInventoryBox() {
        return inventoryBox;
    }

    public void updateInventory(Inventory inventory) {
        this.inventory = inventory;
        refreshDisplay();
    }

    private void refreshDisplay() {
        // Clear existing items in itemsBox
        this.itemsBox.getChildren().clear();

        // Add each item with an image and label
        for (Item item : this.inventory.getItems()) {
            HBox itemBox = new HBox(10); // Container for item image and label

            // Create ImageView for the sprite and set size
            ImageView itemImageView = new ImageView(item.getSprite());
            itemImageView.setFitWidth(20); // Set sprite width
            itemImageView.setFitHeight(20); // Set sprite height

            // Create label for the item name and quantity
            Label itemLabel = new Label(item.getName() + " - Quantity: " + item.getQuantity());

            // Add the image and label to the itemBox
            itemBox.getChildren().addAll(itemImageView, itemLabel);
            this.itemsBox.getChildren().add(itemBox);
        }
    }
}
