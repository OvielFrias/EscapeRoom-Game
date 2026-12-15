public class SimplePuzzle extends Puzzle {
    private String question;
    private String answer;
    private int attempts = 0;

    public SimplePuzzle(String question, String answer) {
        super();
        this.question = question;
        this.answer = answer;
    }

    // Solve the puzzle by checking if the given attempt matches the answer.
    @Override
    public boolean solve(String attempt) {
        attempts++;
        if (attempt.equalsIgnoreCase(answer)) {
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
        } else if (attempts < 3) {
            hintProperty().set("Think carefully. Maybe the answer is simpler than it seems.");
        } else {
            hintProperty().set("Still stuck? The answer might relate more directly to your recent discoveries.");
        }
    }

    public String getQuestion() {
        return question;
    }
}
