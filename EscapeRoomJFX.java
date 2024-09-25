import java.io.FileInputStream;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class EscapeRoomJFX extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Escape the Room");

        AnchorPane root = new AnchorPane();
        Image image = null;

        try {
            FileInputStream input = new FileInputStream(
                "resources/MenuRoom.jpeg"
            );
            image = new Image(input);
        } catch (Exception e) {}

        BackgroundImage backgroundImage = new BackgroundImage(
            image,
            BackgroundRepeat.NO_REPEAT, // repeat X
            BackgroundRepeat.NO_REPEAT, // repeat Y
            BackgroundPosition.CENTER, // position
            new BackgroundSize(
                100, // width  = 100%
                100, // height = 100%
                true, // width is percentage
                true, // height is percentage
                true, // contain image within bounds
                true // cover all of Region content area
            )
        );

        Rectangle r = new Rectangle();
        r.setWidth(200);
        r.setHeight(r.getWidth() * 1.75);
        r.setArcWidth(20);
        r.setArcHeight(20);

        root.setLeftAnchor(r, 10.0);
        root.setBackground(new Background(backgroundImage));
        root.getChildren().add(r);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }
}
