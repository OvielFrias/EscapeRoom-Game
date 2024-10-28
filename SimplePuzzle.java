public class SimplePuzzle extends Puzzle {
    private String question;
    private String answer;
    private int attempts = 0;

    public SimplePuzzle(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    @Override
    public boolean solve(String attempt) {
        attempts++;
        if (attempt.equalsIgnoreCase(answer)) {
            setSolved(true);
            return true;
        }
        return false;
    }

    @Override
    public Hint getHint() {
        if(attempts < 3){
        return new Hint("Think carefully about the clues you've found. Maybe the answer is simpler than it seems.");
    }else{
        return new Hint("Still stuck? The answer might relate more directly to your recent discoveries.");
    }
}
    
    public void resetAttempts(){
        attempts = 0; //Resets attempt count to zero
    }

        public String getQuestion() {
        return question;  // This will be shown to the player
    }
}
