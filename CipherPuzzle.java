public class CipherPuzzle extends Puzzle {
    private String encryptedMessage;
    private String solution;
    private Item requiredItem;  // Could be a decryption key or similar

    public CipherPuzzle(String encryptedMessage, String solution, Item requiredItem) {
        this.encryptedMessage = encryptedMessage;
        this.solution = solution;
        this.requiredItem = requiredItem;
    }

    @Override
    public boolean solve(String attempt) {
        if (attempt.equals(solution)) {
            setSolved(true);
            return true;
        }
        return false;
    }

    @Override
    public Hint getHint() {
        if(!hasRequiredItem()){
        return new Hint("You need the correct key to decrypt this message. Maybe a special item could help.");
    }
        return new Hint("Check your inventory for something that could help with decryption.");
}

    // Optionally check if player has the required item
    public boolean canAttempt(Inventory inventory) {
        return inventory.getItems().contains(requiredItem);
    }
    // Retrieves the encrypted message to display to the player
    public String getEncryptedMessage() {
        return encryptedMessage;
    }
    
}
