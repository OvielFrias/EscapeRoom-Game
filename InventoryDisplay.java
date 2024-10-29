import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class InventoryDisplay {
    private Inventory inventory;
    private HBox inventoryBox;

    public InventoryDisplay(Inventory inventory) {
        this.inventory = inventory;
        this.inventoryBox = new HBox(10);
        addIcons();
    }

    public HBox getInventoryBox() {
        return inventoryBox;

    }

    public void updateInventory(Inventory inventory) {
        this.inventory = inventory;
        addIcons();
    }
    
    public void addIcons(){
        this.inventoryBox.getChildren().clear();
        if (this.inventory.getItems().isEmpty()) {
            return;
        } else {
            for (Item item : this.inventory.getItems()) {
                Label newItem = new Label(item.getName());
                this.inventoryBox.getChildren().add(newItem);
                this.inventory.displayItems();
            }
        }
    }
        
}