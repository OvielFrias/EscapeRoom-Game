import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class MainMenu {

    private final StackPane root;

    public MainMenu() {
        root = new StackPane();
        root.getStyleClass().add("menu-root");

        // Background image (set as a style so the theme's default background doesn't cover it)
        String image = Assets.mediaUri("Main.Menu2.jpeg");
        if (image != null) {
            root.setStyle("-fx-background-image: url('" + image + "');"
                + "-fx-background-size: cover; -fx-background-position: center;");
        }

        Label title = new Label("Escape the Room");
        title.getStyleClass().add("menu-title");

        Label subtitle = new Label("Search each room, solve the puzzles, and find the way out before time runs out.");
        subtitle.getStyleClass().add("menu-subtitle");
        subtitle.setWrapText(true);
        subtitle.setMaxWidth(460);

        Button enter = new Button("Enter");
        enter.setOnAction(e -> GameManager.startNewGame());

        Button leaderboard = new Button("Leaderboard");
        leaderboard.setOnAction(e -> GameManager.showLeaderboard());

        Button exit = new Button("Exit");
        exit.setOnAction(e -> GameManager.quit());

        for (Button b : new Button[] {enter, leaderboard, exit}) {
            b.getStyleClass().add("menu-button");
            b.setPrefWidth(200);
        }

        VBox box = new VBox(12, title, subtitle, enter, leaderboard, exit);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("menu-panel");
        box.setMaxSize(520, 340);

        root.getChildren().add(box);
    }

    public StackPane getMainMenu() {
        return root;
    }
}
