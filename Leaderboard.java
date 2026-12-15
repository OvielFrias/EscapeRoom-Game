import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Stores the fastest escapes in leaderboard.txt (one "name,seconds,date" per line)
 * and builds the leaderboard screen.
 */
public class Leaderboard {

    public static final int MAX_SHOWN = 10;
    private static Path file = Paths.get("leaderboard.txt");

    public record Entry(String name, int seconds, String date) {}

    /** Lets tests point the leaderboard at a temporary file. */
    static void setFile(Path path) {
        file = path;
    }

    public static List<Entry> load() {
        List<Entry> entries = new ArrayList<>();
        if (!Files.exists(file)) {
            return entries;
        }
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                String[] parts = line.split(",", 3);
                if (parts.length < 2) {
                    continue;
                }
                try {
                    String date = parts.length > 2 ? parts[2].trim() : "";
                    entries.add(new Entry(parts[0].trim(), Integer.parseInt(parts[1].trim()), date));
                } catch (NumberFormatException ignored) {
                    // skip malformed lines
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read leaderboard: " + e.getMessage());
        }
        entries.sort(Comparator.comparingInt(Entry::seconds));
        return entries;
    }

    public static void save(String name, int seconds) {
        String clean = name == null ? "" : name.replace(",", " ").replaceAll("\\s+", " ").trim();
        if (clean.isEmpty()) {
            clean = "Anonymous";
        }
        if (clean.length() > 20) {
            clean = clean.substring(0, 20);
        }
        String line = clean + "," + seconds + "," + LocalDate.now() + System.lineSeparator();
        try {
            Files.writeString(file, line, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Could not save score: " + e.getMessage());
        }
    }

    /** Position (1-based) a time would take on the board. */
    public static int rankOf(int seconds) {
        int rank = 1;
        for (Entry e : load()) {
            if (e.seconds() < seconds) {
                rank++;
            }
        }
        return rank;
    }

    public static String formatTime(int totalSeconds) {
        return String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

    // ---- Screen ----

    private final StackPane root;

    public Leaderboard() {
        root = new StackPane();
        root.getStyleClass().add("leaderboard-root");

        Label title = new Label("Fastest Escapes");
        title.getStyleClass().add("menu-title");

        GridPane table = new GridPane();
        table.getStyleClass().add("leaderboard-table");
        table.setHgap(40);
        table.setVgap(6);
        table.setAlignment(Pos.CENTER);

        String[] headers = {"#", "Name", "Time", "Date"};
        for (int c = 0; c < headers.length; c++) {
            Label h = new Label(headers[c]);
            h.getStyleClass().add("leaderboard-header");
            table.add(h, c, 0);
        }

        List<Entry> entries = load();
        if (entries.isEmpty()) {
            Label empty = new Label("No escapes yet. Be the first!");
            empty.getStyleClass().add("leaderboard-cell");
            table.add(empty, 0, 1, 4, 1);
        }
        for (int i = 0; i < Math.min(MAX_SHOWN, entries.size()); i++) {
            Entry e = entries.get(i);
            String[] cells = {String.valueOf(i + 1), e.name(), formatTime(e.seconds()), e.date()};
            for (int c = 0; c < cells.length; c++) {
                Label cell = new Label(cells[c]);
                cell.getStyleClass().add("leaderboard-cell");
                table.add(cell, c, i + 1);
            }
        }

        Button back = new Button("Back to menu");
        back.getStyleClass().add("menu-button");
        back.setOnAction(e -> GameManager.showMainMenu());

        VBox box = new VBox(18, title, table, back);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("menu-panel");
        box.setMaxSize(620, 440);
        root.getChildren().add(box);
    }

    public StackPane getView() {
        return root;
    }
}
