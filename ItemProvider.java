import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
// import javafx.scene.layout.ColumnConstraints;
// import javafx.scene.layout.Pane;
// import javafx.scene.layout.RowConstraints;

public class ItemProvider {

    private Button hammerButton;
    private Button planksButton;
    private Button stairsButton;
    private Item hammer;
    private Item planks;
    private boolean exists;
    private Group group;
    private Image image;
    private ImageView imageView;

    public Group addButtonSet(String task, int level) {
        group = new Group();
        exists = false;
        switch (task) {
            case "wall1":
                if (level == 1) { 
                    exists = true;
                    stairsButton = new Button("Stairs");
                    stairsButton.setLayoutX(500);  
                    stairsButton.setLayoutY(250);  
                    stairsButton.setScaleX(5);
                    stairsButton.setScaleY(10); 
                    stairsButton.setOpacity(0);
                    group.getChildren().add(stairsButton);
                } else {
                    stairsButton = null;
                }
                break;
            case "wall2":
                if (level == 1) { 
                    exists = true;
                    planksButton = new Button();
                    image = new Image(getClass().getResourceAsStream("resources/Buttons/planks.png"));
                    imageView = new ImageView(image);
                    planksButton.setGraphic(imageView);
                    planksButton.setBackground(null);
                    planksButton.setLayoutX(375);  
                    planksButton.setLayoutY(307);  
                    planksButton.setScaleX(1.2);
                    planksButton.setScaleY(1.2); 
                    group.getChildren().add(planksButton);
                    planks = new Item("Planks", ItemType.GENERIC_ITEM, 2, "/resources/Items/lumber.png");
                } else {
                    planksButton = null;
                }
                break;
            case "wall3":
                if (level == 1) { 
                    exists = true;
                    hammerButton = new Button("hammer");
                    image = new Image(getClass().getResourceAsStream("resources/Buttons/hammer.png"));
                    imageView = new ImageView(image);
                    hammerButton.setGraphic(imageView);
                    hammerButton.setBackground(null);
                    hammerButton.setLayoutX(470);  
                    hammerButton.setLayoutY(172);  
                    hammerButton.setScaleX(0.49);
                    hammerButton.setScaleY(0.49);
                    hammer = new Item("Hammer", ItemType.TOOL, 1, "/resources/Items/hammer.png");
                    group.getChildren().add(hammerButton);
                } else {
                    hammerButton = null;
                }
                break;
            case "wall4":
            case "wallS":
                exists = false;
                break;
            default:
                break;
        }
        return group;
    }

    public Item getHammer() {
        return this.hammer;
    }

    public Button getHammerButton() {
        return this.hammerButton;
    }

    public boolean hasItems(){
        return exists;
    }

    public Button getPlanksButton() {
        return this.planksButton;
    }

    public Item getPlanks() {
        return planks;
    }

    public Button getStairButton() {
        return this.stairsButton;
    }

    public Group getGroup() {
        return group;
    }
}
