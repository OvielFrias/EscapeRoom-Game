import javafx.scene.control.Button;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

public class ItemProvider {

    private Button hammerButton;
    private Item hammer;
    private GridPane gridPane;
    private int[] map;

    public GridPane addButtonSet(String task) {
        gridPane = new GridPane();
        map = new int[] {1};
        ColumnConstraints colConstraints = new ColumnConstraints();
        colConstraints.setPrefWidth(100);
        gridPane.getColumnConstraints().add(colConstraints);

        RowConstraints rowConstraints = new RowConstraints();
        rowConstraints.setPrefHeight(100);
        gridPane.getRowConstraints().add(rowConstraints);

        switch (task) {
            case "Task1":
                hammerButton = new Button("Hammer obtain");
                gridPane.add(hammerButton, 0,0);
                hammer = new Item("Hammer", ItemType.TOOL, 1);
                map = new int[1];
                break;
            case "Task2":
                
                break;
            case "Task3":
                
                break;
            default:
                break;
        }
        return gridPane;
    }

    public GridPane getGridPane() {
        return gridPane;
    }

    public Button getHammerButton() {
        return hammerButton;
    }

    public Item gethammer() {
        return hammer;
    }

    public boolean compareMaps(int[] map2) {

        if (this.map == map2)
            return true;

        if (this.map == null || map2 == null || this.map.length != map2.length)
            return false;
    
        for (int i = 0; i < this.map.length; i++) {
            if (this.map[i] != map2[i]) {
                return false;
            }
        }
        return true;

    }
}
