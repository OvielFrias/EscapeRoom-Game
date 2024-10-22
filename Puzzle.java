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
}
