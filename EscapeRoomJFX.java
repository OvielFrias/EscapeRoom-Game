import java.io.FileInputStream;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * Shows a simple Stage with a title, X,Y position and width and height.
 */
public class EscapeRoomJFX extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Escape the Room");

        ImageView imageView = new ImageView();

        try {
            FileInputStream input = new FileInputStream(
                "resources/MenuRoom.jpeg"
            );
            Image image = new Image(input);
            imageView = new ImageView(image);
        } catch (Exception e) {}

        Pane pane = new Pane();

        Scene scene = new Scene(pane);
        pane.getChildren().add(imageView);

        primaryStage.setScene(scene);

        primaryStage.show();
    }
}
