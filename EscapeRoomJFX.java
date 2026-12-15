import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class EscapeRoomJFX extends Application {

    public static final double WIDTH = 1000;
    public static final double HEIGHT = 490;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Escape the Room");
        primaryStage.setResizable(false);

        Scene scene = createScene();
        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.centerOnScreen();

        GameManager.init(primaryStage);
        GameManager.showMainMenu();
        primaryStage.show();
    }

    /** Builds the single scene the whole game uses; screens swap its root. */
    public static Scene createScene() {
        Scene scene = new Scene(new AnchorPane(), WIDTH, HEIGHT);
        String css = Assets.mediaUri("CSS/level.css");
        if (css != null) {
            scene.getStylesheets().add(css);
        }
        return scene;
    }

    @Override
    public void stop() {
        GameManager.quit();
    }
}
