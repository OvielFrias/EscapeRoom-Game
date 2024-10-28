import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public abstract class Puzzle {
    private boolean isSolved = false;

    public abstract boolean solve(String attempt);

    public boolean isSolved() {
        return isSolved;
    }

    protected void setSolved(boolean solved) {
        this.isSolved = solved;
    }

    public abstract Hint getHint();

    public VBox createPuzzleUI() {
        VBox vbox = new VBox();
        TextField inputField = new TextField();
        Button submitButton = new Button("Submit");
        Label hintLabel = new Label(getHint().getMessage());

        submitButton.setOnAction(event -> {
            String attempt = inputField.getText();
            if (solve(attempt)) {
                hintLabel.setText("Puzzle solved!");
            } else {
                hintLabel.setText("Try again!");
            }
        });

        vbox.getChildren().addAll(inputField, submitButton, hintLabel);
        return vbox;
    }
}
