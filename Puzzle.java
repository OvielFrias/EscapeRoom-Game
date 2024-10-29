import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public abstract class Puzzle {
    private boolean isSolved = false;
    private StringProperty hintProperty = new SimpleStringProperty();

    public Puzzle() {
        updateHint(); // Initialize hint when puzzle is created
    }

    // Method to attempt solving the puzzle with a given answer.
    public abstract boolean solve(String attempt);

    // Check if the puzzle has been solved.
    public boolean isSolved() {
        return isSolved;
    }

    // Set the puzzle as solved or unsolved.
    protected void setSolved(boolean solved) {
        this.isSolved = solved;
        updateHint(); // Update the hint based on the solve status.
    }

    // Method to update the hint for the puzzle, to be implemented by subclasses.
    public abstract void updateHint();

    // Property to bind puzzle hints to UI components.
    public StringProperty hintProperty() {
        return hintProperty;
    }

    // Create the UI for the puzzle with input field and submit button.
    public VBox createPuzzleUI() {
        VBox vbox = new VBox();
        TextField inputField = new TextField();
        Button submitButton = new Button("Submit");
        Label hintLabel = new Label();
        hintLabel.textProperty().bind(hintProperty); // Bind hint label to the hint property.

        submitButton.setOnAction(event -> {
            if (solve(inputField.getText())) {
                hintProperty.set("Puzzle solved!");
                inputField.setEditable(false);
                submitButton.setDisable(true);
            } else {
                updateHint(); // Update hint if the attempt is incorrect.
            }
            inputField.clear();
        });

        vbox.getChildren().addAll(inputField, submitButton, hintLabel);
        return vbox;
    }
}
