import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SecondLevel {

    private final AnchorPane root;

    public SecondLevel(Stage stage, int level) {
        root = new AnchorPane();

        Button button = new Button("Second Level");

        Button buttonBack = new Button("Back to First Level");
        buttonBack.setOnAction(value -> {
            buttonBack.setOnAction(null);
            Level firstLevel = new Level(stage,2);
            stage.getScene().setRoot(firstLevel.getFirstLevel());
        });

        VBox vbox = new VBox(button, buttonBack);
        root.getChildren().add(vbox);
    }

    public AnchorPane getSecondLevel() {
        return root;
    }
}
