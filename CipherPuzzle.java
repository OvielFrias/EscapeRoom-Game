public class CipherPuzzle extends Puzzle {
    private String encryptedMessage;
    private String solution;
    private String requiredItemName;
    private Inventory inventory;
    private int attempts = 0;

    public CipherPuzzle(String encryptedMessage, String solution, Item requiredItem, Inventory inventory) {
        this(encryptedMessage, solution, requiredItem.getName(), inventory);
    }

    public CipherPuzzle(String encryptedMessage, String solution, String requiredItemName, Inventory inventory) {
        super();
        this.encryptedMessage = encryptedMessage;
        this.solution = solution;
        this.requiredItemName = requiredItemName;
        this.inventory = inventory;
        updateHint();
    }

    public boolean hasRequiredItem() {
        return inventory.itemExists(requiredItemName);
    }

    // Solve the puzzle by checking if the required item is in the inventory and if the answer matches the solution.
    @Override
    public boolean solve(String attempt) {
        if (isSolved()) {
            return true;
        }
        attempts++;
        if (hasRequiredItem() && normalize(attempt).equals(normalize(solution))) {
            setSolved(true);
            return true;
        }
        return false;
    }

    // Update hint based on the presence of the required item and number of attempts.
    @Override
    public void updateHint() {
        if (isSolved()) {
            hintProperty().set("You cracked the code!");
        } else if (!hasRequiredItem()) {
            hintProperty().set("It's too dark to make out the message. You need a " + requiredItemName.toLowerCase() + ".");
        } else if (attempts == 0) {
            hintProperty().set("");
        } else if (attempts < 3) {
            hintProperty().set("Not quite. Each letter has been shifted along the alphabet.");
        } else {
            hintProperty().set("Not quite. Try moving every letter back three places: D becomes A, E becomes B...");
        }
    }

    @Override
    public String getPrompt() {
        return "Behind the painting, a message is scratched into the wall:\n\n    "
                + encryptedMessage
                + "\n\nUnderneath it: \"Every letter took three steps forward.\"\nWhat is the hidden word?";
    }

    public String getEncryptedMessage() {
        return encryptedMessage;
    }

    /** Caesar shift used to build the puzzle text. */
    public static String caesarShift(String text, int shift) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                sb.append((char) ('A' + Math.floorMod(c - 'A' + shift, 26)));
            } else if (Character.isLowerCase(c)) {
                sb.append((char) ('a' + Math.floorMod(c - 'a' + shift, 26)));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
