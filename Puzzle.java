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
        updateHint();
    }

    public abstract boolean solve(String attempt);

    public boolean isSolved() {
        return isSolved;
    }

    protected void setSolved(boolean solved) {
        this.isSolved = solved;
        updateHint();
    }

    public abstract void updateHint();

    public StringProperty hintProperty() {
        return hintProperty;
    }

    public VBox createPuzzleUI() {
        VBox vbox = new VBox();
        TextField inputField = new TextField();
        Button submitButton = new Button("Submit");
        Label hintLabel = new Label();
        hintLabel.textProperty().bind(hintProperty);

        submitButton.setOnAction(event -> {
            if (solve(inputField.getText())) {
                hintProperty.set("Puzzle solved!");
                inputField.setEditable(false);
                submitButton.setDisable(true);
            } else {
                updateHint();
            }
            inputField.clear();
        });

        vbox.getChildren().addAll(inputField, submitButton, hintLabel);
        return vbox;
    }
}
