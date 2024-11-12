import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class MainMenu extends Application{

    private final AnchorPane root;



    public MainMenu(Stage stage, MediaPlayer mediaPlayer) throws FileNotFoundException{



        root = new AnchorPane();
        Image image = null;
        // Gets Image.
        try {
            FileInputStream input = new FileInputStream(
                "resources/Main.Menu2.jpeg"
            );
            image = new Image(input);
        } catch (Exception e) {}
        // Applies Image.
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
        // Creates buttons and effects.
        Button enter = new Button("Enter");
        enter.setOnAction(value -> {
            enter.setOnAction(null);
            try{
                Level level = new Level(stage,1);
                stage.getScene().setRoot(level.getLevel());
            }
            catch(FileNotFoundException e)
            {
                System.out.println("FILE NOT FOUND");
            }
            
        });
        Button test = new Button("Leaderboard");
        Button exit = new Button("Exit");
        exit.setOnAction(value -> {
            stage.close();
        });

        VBox vbox = new VBox(enter, test, exit);
        root.setBackground(new Background(backgroundImage));
        root.getChildren().add(vbox);

    }

    public AnchorPane getMainMenu() {
        return root;
    }

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        String javaVersion = System.getProperty("java.version");
        String javafxVersion = System.getProperty("javafx.version");
        Label l = new Label("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");
        Scene scene = new Scene(new StackPane(l), 640, 480);
        stage.setScene(scene);
        stage.show();
    }
}
