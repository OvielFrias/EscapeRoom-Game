import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public abstract class Puzzle {
    private boolean isSolved = false;
    private StringProperty hintProperty = new SimpleStringProperty();
    private Runnable onSolved;

    public Puzzle() {
        // Subclasses call updateHint() once their own fields are set.
    }

    // Method to attempt solving the puzzle with a given answer.
    public abstract boolean solve(String attempt);

    // Text shown to the player above the answer box.
    public abstract String getPrompt();

    // Check if the puzzle has been solved.
    public boolean isSolved() {
        return isSolved;
    }

    // Set the puzzle as solved or unsolved.
    protected void setSolved(boolean solved) {
        boolean newlySolved = solved && !this.isSolved;
        this.isSolved = solved;
        updateHint(); // Update the hint based on the solve status.
        if (newlySolved && onSolved != null) {
            onSolved.run();
        }
    }

    /** Code to run once, the moment the puzzle is solved (e.g. reveal a key). */
    public void setOnSolved(Runnable onSolved) {
        this.onSolved = onSolved;
    }

    // Method to update the hint for the puzzle, to be implemented by subclasses.
    public abstract void updateHint();

    // Property to bind puzzle hints to UI components.
    public StringProperty hintProperty() {
        return hintProperty;
    }

    /** Normalizes an answer so "  Echo " and "echo" count the same. */
    protected static String normalize(String s) {
        if (s == null) {
            return "";
        }
        return s.trim().toLowerCase().replaceAll("[,\\s]+", " ");
    }

    // Create the UI for the puzzle with prompt, input field and submit button.
    public VBox createPuzzleUI(Runnable onClose) {
        VBox vbox = new VBox(10);
        vbox.getStyleClass().add("puzzle-panel");
        vbox.setAlignment(Pos.CENTER_LEFT);

        Label prompt = new Label(getPrompt());
        prompt.setWrapText(true);
        prompt.getStyleClass().add("puzzle-prompt");

        TextField inputField = new TextField();
        inputField.setPromptText("Type your answer");
        Button submitButton = new Button("Submit");
        Button closeButton = new Button("Close");
        submitButton.setDefaultButton(true);

        Label hintLabel = new Label();
        hintLabel.setWrapText(true);
        hintLabel.getStyleClass().add("puzzle-hint");
        hintLabel.textProperty().bind(hintProperty); // Bind hint label to the hint property.

        Runnable submit = () -> {
            if (isSolved()) {
                return;
            }
            if (solve(inputField.getText())) {
                inputField.setEditable(false);
                submitButton.setDisable(true);
                closeButton.setText("Continue");
            } else {
                updateHint(); // Update hint if the attempt is incorrect.
                inputField.clear();
            }
        };
        submitButton.setOnAction(e -> submit.run());
        inputField.setOnAction(e -> submit.run());
        closeButton.setOnAction(e -> {
            if (onClose != null) {
                onClose.run();
            }
        });

        HBox buttons = new HBox(10, submitButton, closeButton);
        vbox.getChildren().addAll(prompt, inputField, buttons, hintLabel);
        return vbox;
    }

    public VBox createPuzzleUI() {
        return createPuzzleUI(null);
    }
}
