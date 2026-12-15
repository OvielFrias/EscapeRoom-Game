import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

/**
 * One playable level: the room view on the left, inventory and messages on the right,
 * and a countdown clock. Room-specific content is set up by {@link Room}.
 */
public class Level {

    public static final double VIEW_WIDTH = 720;
    public static final double VIEW_HEIGHT = 480;

    private final int level;
    private final AnchorPane root;
    private final TextArea infoBox;
    private final InventoryDisplay inventory;
    private final KeyProvider keyProvider = new KeyProvider();

    private final Pane scenePane = new Pane();   // wall picture + clickable things
    private final Pane hudPane = new Pane();     // arrows, menu button, clock
    private final StackPane modalPane = new StackPane(); // puzzles and end screens

    private final Button moveRightButton;
    private final Button moveLeftButton;
    private final Button backButton;
    private final Label clockLabel;

    private Room room;
    private TimeCounter timer;
    private int timeLimitInSeconds = 300;
    private String levelName;
    private String intro;
    private boolean finished;

    public Level(int level) {
        this.level = level;
        loadProperties();

        root = new AnchorPane();
        root.getStyleClass().add("level-root");
        root.setPrefSize(EscapeRoomJFX.WIDTH, EscapeRoomJFX.HEIGHT);

        // ---- Right-hand sidebar: level name, inventory, messages ----
        Label levelLabel = new Label("Room " + level + (levelName != null ? ": " + levelName : ""));
        levelLabel.getStyleClass().add("panel-title");

        infoBox = new TextArea();
        infoBox.setEditable(false);
        infoBox.setWrapText(true);
        infoBox.getStyleClass().add("info-box");

        inventory = new InventoryDisplay(10, infoBox);
        inventory.getInventoryBox().setPrefHeight(170);
        inventory.getInventoryBox().setMinHeight(170);

        VBox sidebar = new VBox(8, levelLabel, inventory.getInventoryBox(), infoBox);
        sidebar.getStyleClass().add("sidebar");
        VBox.setVgrow(infoBox, Priority.ALWAYS);
        AnchorPane.setTopAnchor(sidebar, 5.0);
        AnchorPane.setBottomAnchor(sidebar, 5.0);
        AnchorPane.setRightAnchor(sidebar, 5.0);
        sidebar.setPrefWidth(260);

        // ---- Room view ----
        Pane view = new Pane(scenePane, hudPane, modalPane);
        view.setPrefSize(VIEW_WIDTH, VIEW_HEIGHT);
        view.setMaxSize(VIEW_WIDTH, VIEW_HEIGHT);
        view.setClip(new Rectangle(VIEW_WIDTH, VIEW_HEIGHT));
        modalPane.setPrefSize(VIEW_WIDTH, VIEW_HEIGHT);
        modalPane.setVisible(false);
        modalPane.getStyleClass().add("modal-backdrop");
        hudPane.setPickOnBounds(false);
        AnchorPane.setLeftAnchor(view, 5.0);
        AnchorPane.setTopAnchor(view, 5.0);

        root.getChildren().addAll(view, sidebar);

        // ---- HUD ----
        moveRightButton = navButton("Navigation/rightArrowSprite.png", ">");
        moveRightButton.setId("moveRight");
        moveRightButton.setLayoutX(660);
        moveRightButton.setLayoutY(200);

        moveLeftButton = navButton("Navigation/leftArrowSprite.png", "<");
        moveLeftButton.setId("moveLeft");
        moveLeftButton.setLayoutX(10);
        moveLeftButton.setLayoutY(200);

        backButton = new Button("Back");
        backButton.setId("back");
        backButton.getStyleClass().add("hud-button");
        backButton.setLayoutX(330);
        backButton.setLayoutY(430);
        backButton.setVisible(false);

        Button menuButton = new Button("Main Menu");
        menuButton.setId("mainMenu");
        menuButton.getStyleClass().add("hud-button");
        menuButton.setLayoutX(10);
        menuButton.setLayoutY(438);
        menuButton.setOnAction(e -> GameManager.showMainMenu());

        clockLabel = new Label();
        clockLabel.setId("clock");
        clockLabel.getStyleClass().add("clock");
        clockLabel.setAlignment(Pos.CENTER);
        clockLabel.setLayoutX(VIEW_WIDTH / 2 - 150);
        clockLabel.setLayoutY(8);

        hudPane.getChildren().addAll(moveLeftButton, moveRightButton, backButton, menuButton, clockLabel);

        // ---- Room content ----
        room = new Room(level, this);
        moveRightButton.setOnAction(ActionHandler.moveRightInteraction(room, this));
        moveLeftButton.setOnAction(ActionHandler.moveLeftInteraction(room, this));

        infoBox.setText(intro != null ? intro + "\n" : "You wake up in a mysterious room!\nSearch the room to find clues.\n");
        infoBox.appendText("Tip: move your mouse over the room to find things you can click.\n");
        showWall(room.getCurrent());
    }

    private Button navButton(String sprite, String fallbackText) {
        Button b = new Button();
        b.getStyleClass().add("nav-button");
        Image image = Assets.image(sprite);
        if (image != null) {
            b.setGraphic(new ImageView(image));
        } else {
            b.setText(fallbackText);
        }
        return b;
    }

    private void loadProperties() {
        File file = Assets.file("Rooms/" + level + "/properties.json");
        try {
            JsonNode properties;
            ObjectMapper mapper = new ObjectMapper();
            if (file.exists()) {
                properties = mapper.readTree(file);
            } else {
                InputStream in = Level.class.getResourceAsStream("/resources/Rooms/" + level + "/properties.json");
                if (in == null) {
                    return; // keep defaults
                }
                properties = mapper.readTree(in);
            }
            timeLimitInSeconds = properties.path("timeLimit").asInt(timeLimitInSeconds);
            levelName = properties.path("name").asText(null);
            intro = properties.path("intro").asText(null);
        } catch (IOException ioExc) {
            System.out.println("Could not read level properties: " + ioExc.getMessage());
        }
    }

    /** True if the resources folder has a room with this number. */
    public static boolean exists(int level) {
        return GameManager.resourceExists("Rooms/" + level + "/wall1.jpg");
    }

    /** Starts the countdown. Called once the level is on screen. */
    public void start() {
        if (timer != null) {
            return;
        }
        timer = new TimeCounter(true, timeLimitInSeconds, clockLabel, 300, 40, false);
        timer.setOnTimeUp(this::showGameOver);
        Thread thread = new Thread(timer, "level-" + level + "-timer");
        thread.setDaemon(true);
        thread.start();
    }

    public void stopTimer() {
        if (timer != null) {
            timer.cancel();
        }
    }

    // ---- Views ----

    /** Shows one wall of the room with its clickable things. */
    public void showWall(Wall wall) {
        scenePane.getChildren().setAll(wall.createImageView(), wall.getOverlay());
        moveLeftButton.setVisible(true);
        moveRightButton.setVisible(true);
        backButton.setVisible(false);
    }

    /** Shows a close-up picture (like the stairs) with a Back button to the current wall. */
    public void showCloseUp(ImageView picture, Group overlay) {
        picture.setFitWidth(VIEW_WIDTH);
        picture.setFitHeight(VIEW_HEIGHT);
        scenePane.getChildren().setAll(picture, overlay);
        moveLeftButton.setVisible(false);
        moveRightButton.setVisible(false);
        backButton.setVisible(true);
        backButton.setOnAction(e -> showWall(room.getCurrent()));
    }

    private void showModal(Node content) {
        modalPane.getChildren().setAll(content);
        modalPane.setVisible(true);
    }

    public void closeModal() {
        modalPane.getChildren().clear();
        modalPane.setVisible(false);
    }

    public boolean isModalOpen() {
        return modalPane.isVisible();
    }

    /** Opens a puzzle on top of the room. afterClose runs when the player closes it. */
    public void openPuzzle(Puzzle puzzle, Runnable afterClose) {
        if (finished) {
            return;
        }
        puzzle.updateHint(); // the player may have picked up something since last time
        VBox ui = puzzle.createPuzzleUI(() -> {
            closeModal();
            if (afterClose != null) {
                afterClose.run();
            }
        });
        ui.setMaxSize(460, Region.USE_PREF_SIZE);
        showModal(ui);
    }

    // ---- Winning and losing ----

    /** The player got out of this room. */
    public void complete() {
        if (finished) {
            return;
        }
        finished = true;
        stopTimer();
        int used = timer != null ? timer.getElapsedSeconds() : 0;

        if (level >= GameManager.LAST_LEVEL || !exists(level + 1)) {
            GameManager.levelCompleted(level, used);
            return;
        }

        Label title = new Label("Room " + level + " escaped!");
        title.getStyleClass().add("modal-title");
        Label time = new Label("Time in this room: " + Leaderboard.formatTime(used));
        Button next = new Button("Next room");
        next.setId("nextRoom");
        next.setDefaultButton(true);
        next.setOnAction(e -> GameManager.levelCompleted(level, used));
        VBox box = panel(title, time, next);
        showModal(box);
    }

    public void showGameOver() {
        if (finished) {
            return;
        }
        finished = true;
        stopTimer();
        infoBox.appendText("Time's up!\n");

        Label title = new Label("Time's up!");
        title.getStyleClass().add("modal-title");
        Label text = new Label("The lights go out. You didn't make it out of room " + level + " in time.");
        text.setWrapText(true);
        Button retry = new Button("Try again");
        retry.setId("retry");
        retry.setDefaultButton(true);
        retry.setOnAction(e -> GameManager.startLevel(level));
        Button menu = new Button("Main menu");
        menu.setOnAction(e -> GameManager.showMainMenu());
        showModal(panel(title, text, new HBox(10, retry, menu)));
    }

    public void showVictory(int totalSeconds) {
        finished = true;
        Label title = new Label("You escaped!");
        title.getStyleClass().add("modal-title");
        Label time = new Label("Total time: " + Leaderboard.formatTime(totalSeconds));
        Label rank = new Label("That puts you #" + Leaderboard.rankOf(totalSeconds) + " on the leaderboard.");

        TextField name = new TextField();
        name.setId("playerName");
        name.setPromptText("Your name");
        Button save = new Button("Save score");
        save.setId("saveScore");
        save.setDefaultButton(true);
        Button board = new Button("Leaderboard");
        board.setOnAction(e -> GameManager.showLeaderboard());
        Button menu = new Button("Main menu");
        menu.setOnAction(e -> GameManager.showMainMenu());

        save.setOnAction(e -> {
            Leaderboard.save(name.getText(), totalSeconds);
            save.setDisable(true);
            name.setDisable(true);
            save.setText("Saved!");
        });

        showModal(panel(title, time, rank, new HBox(10, name, save), new HBox(10, board, menu)));
    }

    private VBox panel(Node... children) {
        VBox box = new VBox(12, children);
        box.getStyleClass().add("puzzle-panel");
        box.setAlignment(Pos.CENTER_LEFT);
        box.setMaxSize(460, Region.USE_PREF_SIZE);
        return box;
    }

    // ---- Accessors used by Room / ActionHandler ----

    public void say(String message) {
        infoBox.appendText(message + "\n");
    }

    public TextArea getInfoBox() {
        return infoBox;
    }

    public InventoryDisplay getInventory() {
        return inventory;
    }

    public KeyProvider getKeyProvider() {
        return keyProvider;
    }

    public int getLevelNumber() {
        return level;
    }

    public Room getRoom() {
        return room;
    }

    public boolean isFinished() {
        return finished;
    }

    public TimeCounter getTimer() {
        return timer;
    }

    public Pane getScenePane() {
        return scenePane;
    }

    public AnchorPane getLevel() {
        return root;
    }
} // end of class
