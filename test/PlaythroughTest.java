import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javafx.application.Platform;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.WritableImage;
import javafx.stage.Stage;
import javax.imageio.ImageIO;

/**
 * Plays the whole game by clicking its buttons, checking the state after each step.
 * Pass a folder as the first argument to also save screenshots of each screen there.
 * Run it with test/run-tests.bat (Windows) or test/run-tests.sh.
 */
public class PlaythroughTest {

    static int checks = 0;
    static Scene scene;
    static String shotDir;

    public static void main(String[] args) throws Exception {
        shotDir = args.length > 0 ? args[0] : null;
        CountDownLatch started = new CountDownLatch(1);
        Platform.startup(started::countDown);
        started.await();

        AtomicReference<Throwable> failure = new AtomicReference<>();
        CountDownLatch done = new CountDownLatch(1);
        Platform.runLater(() -> {
            try {
                playthrough();
            } catch (Throwable t) {
                failure.set(t);
            } finally {
                done.countDown();
            }
        });
        done.await(60, TimeUnit.SECONDS);
        if (failure.get() != null) {
            failure.get().printStackTrace();
            System.out.println("PLAYTHROUGH FAILED after " + checks + " checks");
            System.exit(1);
        }
        System.out.println("Playthrough passed: " + checks + " checks");

        timerTest();
        Platform.runLater(GameManager::quit);
        System.out.println("ALL TESTS PASSED");
        System.exit(0);
    }

    static void check(boolean cond, String what) {
        checks++;
        if (!cond) {
            throw new AssertionError("Check failed: " + what);
        }
    }

    static Node byId(String id) {
        return scene.getRoot().lookup("#" + id);
    }

    static void click(String id) {
        Node n = byId(id);
        check(n instanceof Button, "button #" + id + " is on screen");
        check(n.isVisible(), "button #" + id + " is visible");
        ((Button) n).fire();
    }

    static Button buttonWithText(String text) {
        for (Node n : scene.getRoot().lookupAll(".button")) {
            if (n instanceof Button b && text.equals(b.getText()) && b.isVisible()) {
                return b;
            }
        }
        throw new AssertionError("No visible button with text " + text);
    }

    static String info() {
        Level level = GameManager.getCurrentLevel();
        return level == null ? "" : level.getInfoBox().getText();
    }

    static boolean has(String item) {
        return GameManager.getCurrentLevel().getInventory().itemExists(item);
    }

    static void answer(String text) {
        TextField field = (TextField) scene.getRoot().lookup(".puzzle-panel .text-field");
        check(field != null, "puzzle answer box is open");
        field.setText(text);
        buttonWithText("Submit").fire();
    }

    static void shot(String name) throws Exception {
        if (shotDir == null) return;
        scene.getRoot().applyCss();
        scene.getRoot().layout();
        WritableImage img = scene.snapshot(null);
        BufferedImage buf = SwingFXUtils.fromFXImage(img, null);
        ImageIO.write(buf, "png", new File(shotDir, name + ".png"));
    }

    static void turnRight(int times) {
        for (int i = 0; i < times; i++) click("moveRight");
    }

    static void playthrough() throws Exception {
        Path board = Files.createTempFile("leaderboard", ".txt");
        Files.delete(board);
        Leaderboard.setFile(board);

        Stage stage = new Stage();
        scene = EscapeRoomJFX.createScene();
        stage.setScene(scene);
        GameManager.init(stage);

        // ---- Main menu ----
        GameManager.showMainMenu();
        shot("01-main-menu");
        buttonWithText("Enter").fire();

        // ---- Room 1 ----
        Level l1 = GameManager.getCurrentLevel();
        check(l1 != null && l1.getLevelNumber() == 1, "room 1 started");
        check(byId("nextRoom") == null, "no shortcut button to skip the level");
        check(byId("blueKey") == null, "key is hidden until the safe is opened");
        shot("02-room1");

        // Walking around never stacks screens on top of each other
        turnRight(8);
        check(l1.getScenePane().getChildren().size() == 2, "only one wall shown at a time");

        // Stairs are broken at first
        click("stairs");
        click("stairsDoor");
        check(info().contains("cannot make it to the door"), "can't reach the door on broken stairs");
        click("fixStairs");
        check(info().contains("nothing to fix them with"), "can't fix stairs empty-handed");
        click("back");

        // Safe riddle
        click("safe");
        check(l1.isModalOpen(), "safe puzzle opens");
        answer("wind");
        check(!l1.getRoom().getSafePuzzle().isSolved(), "wrong answer rejected");
        shot("03-safe-puzzle");
        answer("  ECHO ");
        check(l1.getRoom().getSafePuzzle().isSolved(), "riddle solved with 'echo'");
        buttonWithText("Continue").fire();
        check(!l1.isModalOpen(), "puzzle closes");
        click("blueKey");
        check(has("Blue Key"), "picked up the Blue key");
        check(byId("blueKey") == null, "key removed from the wall");

        // Planks (wall 2) and hammer (wall 3)
        turnRight(1);
        click("planks");
        check(has("Planks"), "picked up planks");
        turnRight(1);
        click("hammer");
        check(has("Hammer"), "picked up hammer");
        turnRight(1);
        click("workbench");
        check(info().contains("workbench"), "workbench gives a hint");
        turnRight(1);

        // Fix the stairs and leave
        click("stairs");
        click("fixStairs");
        check(l1.getRoom().isStairsFixed(), "stairs fixed");
        check(!has("Hammer") && !has("Planks"), "hammer and planks used up");
        click("stairsDoor");
        check(l1.isFinished(), "room 1 completed");
        shot("04-room1-complete");
        click("nextRoom");

        // ---- Room 2 ----
        Level l2 = GameManager.getCurrentLevel();
        check(l2 != l1 && l2.getLevelNumber() == 2, "room 2 started");
        check(l1.getTimer().isCancelled() || l1.getTimer().isDone(), "room 1 timer stopped");
        click("door");
        check(info().contains("locked"), "room 2 door is locked");
        turnRight(2);
        click("painting");
        check(!l2.isModalOpen() && info().contains("too dark"), "painting needs a light");
        turnRight(2);
        click("bookshelf");
        check(has("Flashlight"), "found the flashlight");
        shot("05-room2");
        turnRight(2);
        click("painting");
        check(l2.isModalOpen(), "cipher puzzle opens with flashlight");
        check(((Label) scene.getRoot().lookup(".puzzle-prompt")).getText().contains("VKDGRZ"), "cipher text shown");
        shot("06-cipher-puzzle");
        answer("shadow");
        check(l2.getRoom().getPaintingPuzzle().isSolved(), "cipher solved");
        buttonWithText("Continue").fire();
        click("redKey");
        check(has("Red Key"), "picked up the Red key");
        turnRight(2);
        click("door");
        check(l2.isFinished(), "room 2 completed");
        click("nextRoom");

        // ---- Room 3 ----
        Level l3 = GameManager.getCurrentLevel();
        check(l3.getLevelNumber() == 3, "room 3 started");
        click("windowLeft");
        check(info().contains("remembers the keys"), "window gives the final hint");
        shot("07-room3");
        click("moveLeft");
        click("exitDoor");
        answer("red blue");
        check(!l3.getRoom().getExitPuzzle().isSolved(), "wrong key order rejected");
        answer("Blue, Red");
        check(l3.getRoom().getExitPuzzle().isSolved(), "exit code accepted");
        buttonWithText("Continue").fire();
        check(l3.isFinished(), "escaped room 3");

        // ---- Victory and leaderboard ----
        TextField name = (TextField) byId("playerName");
        check(name != null, "victory screen asks for a name");
        name.setText("Tester");
        shot("08-victory");
        click("saveScore");
        List<Leaderboard.Entry> entries = Leaderboard.load();
        check(entries.size() == 1 && entries.get(0).name().equals("Tester"), "score saved");
        buttonWithText("Leaderboard").fire();
        check(scene.getRoot().lookupAll(".leaderboard-cell").stream()
                .anyMatch(n -> ((Label) n).getText().equals("Tester")), "leaderboard lists the score");
        shot("09-leaderboard");
        buttonWithText("Back to menu").fire();
        check(scene.getRoot().lookup(".menu-title") != null, "back on the main menu");

        // ---- Game over screen ----
        GameManager.startLevel(1);
        Level again = GameManager.getCurrentLevel();
        again.showGameOver();
        check(again.isFinished() && byId("retry") != null, "game over screen shows retry");
        shot("10-game-over");
        click("retry");
        check(GameManager.getCurrentLevel() != again && GameManager.getCurrentLevel().getLevelNumber() == 1, "retry restarts the room");
        GameManager.showMainMenu();
        Files.deleteIfExists(board);
    }

    static void timerTest() throws Exception {
        CountDownLatch timeUp = new CountDownLatch(1);
        AtomicReference<TimeCounter> ref = new AtomicReference<>();
        AtomicReference<Label> label = new AtomicReference<>();
        CountDownLatch made = new CountDownLatch(1);
        Platform.runLater(() -> {
            Label l = new Label();
            TimeCounter t = new TimeCounter(true, 3, l, 100, 20, true);
            t.setTickMillis(20);
            t.setOnTimeUp(timeUp::countDown);
            ref.set(t);
            label.set(l);
            made.countDown();
        });
        made.await();
        Thread th = new Thread(ref.get());
        th.setDaemon(true);
        th.start();
        check(timeUp.await(5, TimeUnit.SECONDS), "countdown calls time-up at zero");
        th.join(2000);
        check(!th.isAlive(), "timer thread stops at zero");
        CountDownLatch read = new CountDownLatch(1);
        AtomicReference<String> text = new AtomicReference<>();
        Platform.runLater(() -> { text.set(label.get().getText()); read.countDown(); });
        read.await();
        check(text.get().endsWith("00:00"), "clock shows 00:00, got " + text.get());
        check(ref.get().format(3725).endsWith("01:02:05"), "hour formatting");
        System.out.println("Timer test passed");
    }
}
