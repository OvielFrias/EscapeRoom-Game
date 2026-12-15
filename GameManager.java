import java.io.File;
import javafx.scene.Parent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

/**
 * Keeps track of the game as a whole: which screen is showing, the music,
 * the total time spent across levels, and moving between levels.
 */
public final class GameManager {

    public static final int LAST_LEVEL = 3;

    private static Stage stage;
    private static MediaPlayer music;
    private static String currentTrack;
    private static Level currentLevel;
    private static int totalSeconds;

    private GameManager() {}

    public static void init(Stage primaryStage) {
        stage = primaryStage;
    }

    public static Stage getStage() {
        return stage;
    }

    public static void showMainMenu() {
        endCurrentLevel();
        playMusic("Background.mp3", true);
        setRoot(new MainMenu().getMainMenu());
    }

    public static void showLeaderboard() {
        playMusic("Leaderboard.mp3", true);
        setRoot(new Leaderboard().getView());
    }

    public static void startNewGame() {
        totalSeconds = 0;
        startLevel(1);
    }

    public static void startLevel(int level) {
        endCurrentLevel();
        playMusic("Level1.mp3", true);
        currentLevel = new Level(level);
        setRoot(currentLevel.getLevel());
        currentLevel.start();
    }

    /** Called by a level when the player escapes it. */
    public static void levelCompleted(int level, int secondsUsed) {
        totalSeconds += secondsUsed;
        if (level >= LAST_LEVEL || !Level.exists(level + 1)) {
            if (currentLevel != null) {
                currentLevel.stopTimer();
            }
            playMusic("Exit.Victory.mp3", false);
            currentLevel.showVictory(totalSeconds);
        } else {
            startLevel(level + 1);
        }
    }

    public static Level getCurrentLevel() {
        return currentLevel;
    }

    public static int getTotalSeconds() {
        return totalSeconds;
    }

    public static void quit() {
        endCurrentLevel();
        stopMusic();
        if (stage != null) {
            stage.close();
        }
    }

    private static void endCurrentLevel() {
        if (currentLevel != null) {
            currentLevel.stopTimer();
            currentLevel = null;
        }
    }

    private static void setRoot(Parent root) {
        if (stage != null && stage.getScene() != null) {
            stage.getScene().setRoot(root);
        }
    }

    public static void playMusic(String track, boolean loop) {
        if (track.equals(currentTrack) && music != null) {
            return; // already playing
        }
        stopMusic();
        String uri = Assets.mediaUri(track);
        if (uri == null) {
            return;
        }
        try {
            music = new MediaPlayer(new Media(uri));
            music.setCycleCount(loop ? MediaPlayer.INDEFINITE : 1);
            music.setVolume(0.5);
            music.play();
            currentTrack = track;
        } catch (Exception e) {
            // Missing codecs or no audio device should never stop the game.
            System.out.println("Could not play " + track + ": " + e.getMessage());
            music = null;
            currentTrack = null;
        }
    }

    public static void stopMusic() {
        if (music != null) {
            music.stop();
            music.dispose();
            music = null;
        }
        currentTrack = null;
    }

    static boolean resourceExists(String path) {
        return new File("resources/" + path).exists()
                || GameManager.class.getResource("/resources/" + path) != null;
    }
}
