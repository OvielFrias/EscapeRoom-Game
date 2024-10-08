import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.FileNotFoundException;

public class EscapeRoomJFX extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException{
        // Creates the Stage and sets properties.
        primaryStage.setTitle("Escape the Room");
        primaryStage.setWidth(720);  
        primaryStage.setHeight(510); 
        primaryStage.centerOnScreen();
        // primaryStage.setFullScreen(true);
        // Objects to load the scene.
        AnchorPane root = new AnchorPane();
        Scene scene = new Scene(root);
        // Sets the scenes from the MainMenu class file to
        primaryStage.setScene(scene);
        MainMenu mainMenu = new MainMenu(primaryStage);
        primaryStage.getScene().setRoot(mainMenu.getMainMenu());
        primaryStage.show();
    }
}
// Initializes the scene in a class
//test.setOnAction(value -> {
//    MainMenu mainMenu = new MainMenu(primaryStage);
//    primaryStage.getScene().setRoot(mainMenu.getMainMenu());
//});
