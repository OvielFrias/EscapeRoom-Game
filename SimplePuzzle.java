public class SimplePuzzle extends Puzzle {
    private String question;
    private String answer;
    private String[] hints;
    private int attempts = 0;

    public SimplePuzzle(String question, String answer) {
        this(question, answer,
            "Think carefully. Maybe the answer is simpler than it seems.",
            "Still stuck? The answer might relate more directly to your recent discoveries.");
    }

    /**
     * @param firstHint shown for the first couple of wrong attempts
     * @param laterHint shown after 3 or more wrong attempts
     */
    public SimplePuzzle(String question, String answer, String firstHint, String laterHint) {
        super();
        this.question = question;
        this.answer = answer;
        this.hints = new String[] {firstHint, laterHint};
        hintProperty().set("");
    }

    // Solve the puzzle by checking if the given attempt matches the answer.
    @Override
    public boolean solve(String attempt) {
        if (isSolved()) {
            return true;
        }
        attempts++;
        if (normalize(attempt).equals(normalize(answer))) {
            setSolved(true);
            return true;
        }
        return false;
    }

    // Update the hint based on the number of attempts.
    @Override
    public void updateHint() {
        if (isSolved()) {
            hintProperty().set("Congratulations! Puzzle solved.");
        } else if (attempts == 0) {
            hintProperty().set("");
        } else if (attempts < 3) {
            hintProperty().set("Not quite. " + hints[0]);
        } else {
            hintProperty().set("Not quite. " + hints[1]);
        }
    }

    @Override
    public String getPrompt() {
        return question;
    }

    public String getQuestion() {
        return question;
    }

    public int getAttempts() {
        return attempts;
    }
}
