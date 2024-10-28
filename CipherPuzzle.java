public class CipherPuzzle extends Puzzle {
    private String encryptedMessage;
    private String solution;
    private Item requiredItem;
    private Inventory inventory;

    public CipherPuzzle(String encryptedMessage, String solution, Item requiredItem, Inventory inventory) {
        super();
        this.encryptedMessage = encryptedMessage;
        this.solution = solution;
        this.requiredItem = requiredItem;
        this.inventory = inventory;
    }

    @Override
    public boolean solve(String attempt) {
        if (inventory.getItems().contains(requiredItem) && attempt.equals(solution)) {
            setSolved(true);
            return true;
        }
        return false;
    }

    @Override
    public void updateHint() {
        if (!inventory.getItems().contains(requiredItem)) {
            hintProperty().set("You need the correct key to decrypt this message.");
        } else {
            hintProperty().set("Check your inventory for something that could help with decryption.");
        }
    }

    public String getEncryptedMessage() {
        return encryptedMessage;
    }
}
