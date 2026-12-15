import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import java.io.FileNotFoundException;

public class EscapeRoomJFX extends Application {

    private MediaPlayer mediaPlayer;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {
        // Set up the primary stage properties
        primaryStage.setTitle("Escape the Room");
        primaryStage.setWidth(1000);
        primaryStage.setHeight(530);
        primaryStage.centerOnScreen();

        // Root layout
        AnchorPane root = new AnchorPane();
        Scene scene = new Scene(root);

        // Initialize and play background music
        setupBackgroundMusic();

        // Initialize main menu and set the scene, passing mediaPlayer to maintain music
        primaryStage.setScene(scene);
        MainMenu mainMenu = new MainMenu(primaryStage, mediaPlayer);
        primaryStage.getScene().setRoot(mainMenu.getMainMenu());
        primaryStage.show();
    }

    private void setupBackgroundMusic() {
        // Locate the audio file
        String musicFile = "resources/Level1.mp3";  // Ensure this path is correct
        File file = new File(musicFile);

        if (!file.exists()) {
            System.out.println("Music file not found: " + musicFile);
            return;
        }

        try {
            // Load and play the music file
            Media sound = new Media(file.toURI().toString());
            mediaPlayer = new MediaPlayer(sound);

            // Set to loop and play music
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            mediaPlayer.play();
            System.out.println("Background music started successfully.");
        } catch (Exception e) {
            System.out.println("Error loading media file: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        // Stop the media player when the application closes
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }
}

// Initializes the scene in a class
//test.setOnAction(value -> {
//    MainMenu mainMenu = new MainMenu(primaryStage);
//    primaryStage.getScene().setRoot(mainMenu.getMainMenu());
//});
