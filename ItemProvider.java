import javafx.scene.control.Button;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class ItemProvider {

    private Button hammerButton;
    private Button planksButton;
    private Button stairsButton;
    private Item hammer;
    private Item planks;
    private GridPane gridPane;
    private boolean exists;

    public GridPane addButtonSet(String task) {
        gridPane = new GridPane();
        ColumnConstraints colConstraints = new ColumnConstraints();
        colConstraints.setPrefWidth(100);
        gridPane.getColumnConstraints().add(colConstraints);

        RowConstraints rowConstraints = new RowConstraints();
        rowConstraints.setPrefHeight(100);
        gridPane.getRowConstraints().add(rowConstraints);

        switch (task) {
            case "wall1":
                exists = true;
                stairsButton = new Button("Stairs");
                gridPane.add(stairsButton, 20, 50);
                break;
            case "wall2":   
                exists = true;
                planksButton = new Button("planks");
                gridPane.add(planksButton, 10, 50);
                planks = new Item("Planks", ItemType.GENERIC_ITEM, 2, "/resources/Items/lumber.png");
                break;
            case "wall3":
                exists = true;
                hammerButton = new Button("hammer");
                gridPane.add(hammerButton, 50, 50);
                hammer = new Item("Hammer", ItemType.TOOL, 1, "/resources/Items/hammer.png");
                break;
            case "wall4":
                exists = false;
                break;
            case "wallS":
                exists = false;
                
                break;
            default:
                break;
        }
        return gridPane;
    }

    public Item getHammer() {
        return this.hammer;
    }

    public Button getHammerButton() {
        return this.hammerButton;
    }

    public GridPane getGridPane() {
        return this.gridPane;
    }

    public boolean hasItems(){
        return exists;
    }

    public Button getPlanksButton() {
        return planksButton;
    }

    public Item getPlanks() {
        return planks;
    }

    public Button getStairButton() {
        return this.stairsButton;
    }
}
