public class SimplePuzzle extends Puzzle {
    private String question;
    private String answer;

    public SimplePuzzle(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    @Override
    public boolean solve(String attempt) {
        if (attempt.equalsIgnoreCase(answer)) {
            setSolved(true);
            return true;
        }
        return false;
    }

    @Override
    public Hint getHint() {
        return new Hint("Think carefully about the clues you've found. Maybe the answer is simpler than it seems.");
    }
    
    public String getQuestion() {
        return question;  // This will be shown to the player
    }
}
