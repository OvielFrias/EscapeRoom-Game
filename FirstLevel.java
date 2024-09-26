import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FirstLevel {

    private final AnchorPane root;

    public FirstLevel(Stage stage) {
        root = new AnchorPane();

        Button button = new Button("first Level");

        Button button2 = new Button("back");
        button2.setOnAction(value -> {
            button2.setOnAction(null);
            MainMenu mainMenu = new MainMenu(stage);
            stage.getScene().setRoot(mainMenu.getMainMenu());
        });

        VBox vbox = new VBox(button, button2);
        root.getChildren().add(vbox);
    }

    public AnchorPane getFirstLevel() {
        return root;
    }
}
