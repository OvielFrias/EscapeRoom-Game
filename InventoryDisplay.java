import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;

public class InventoryDisplay extends Inventory {
    private VBox inventoryBox;
    private Label title;
    private VBox itemsBox; // Separate VBox for items
    private TextArea infoBox;

    public InventoryDisplay(int capacity, TextArea infoBox) {
        super(capacity, infoBox);
        this.infoBox = infoBox;

        // Main container with title and items
        this.inventoryBox = new VBox(5);
        this.inventoryBox.setPadding(new Insets(10, 10, 10, 10));
        this.inventoryBox.getStyleClass().add("inventory-box");

        // Title setup
        this.title = new Label("Inventory");
        this.title.getStyleClass().add("panel-title");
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
        refreshDisplay();
    }

    @Override
    public boolean addItem(Item item) {
        boolean added = super.addItem(item);
        if (added)
            refreshDisplay();
        return added;
    }

    @Override
    public boolean removeItem(String itemName, int quantity) {
        boolean removed = super.removeItem(itemName, quantity);
        if (removed)
            refreshDisplay();
        return removed;
    }

    private void refreshDisplay() {
        this.itemsBox.getChildren().clear();

        if (getItems().isEmpty()) {
            Label empty = new Label("(empty)");
            empty.getStyleClass().add("inventory-empty");
            this.itemsBox.getChildren().add(empty);
            return;
        }

        // Add each item with an image and label; clicking an item describes it
        for (Item item : getItems()) {
            HBox itemBox = new HBox(10);
            itemBox.setAlignment(Pos.CENTER_LEFT);
            itemBox.getStyleClass().add("inventory-item");
            itemBox.setCursor(Cursor.HAND);

            ImageView itemImageView = new ImageView(item.getSprite());
            itemImageView.setFitWidth(24);
            itemImageView.setFitHeight(24);
            itemImageView.setPreserveRatio(true);

            String label = item.getQuantity() > 1
                    ? item.getName() + " x" + item.getQuantity()
                    : item.getName();
            Label itemLabel = new Label(label);

            itemBox.getChildren().addAll(itemImageView, itemLabel);
            Tooltip.install(itemBox, new Tooltip("Click to inspect"));
            itemBox.setOnMouseClicked(e -> item.action(infoBox));
            this.itemsBox.getChildren().add(itemBox);
        }
    }
}
