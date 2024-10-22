import java.util.List;

public class PuzzleManager {
    private List<Puzzle> puzzles;

    public PuzzleManager(List<Puzzle> puzzles) {
        this.puzzles = puzzles;
    }

    public boolean areAllPuzzlesSolved() {
        for (Puzzle puzzle : puzzles) {
            if (!puzzle.isSolved()) {
                return false;
            }
        }
        return true;
    }

    public Puzzle getNextPuzzle() {
        for (Puzzle puzzle : puzzles) {
            if (!puzzle.isSolved()) {
                return puzzle;
            }
        }
        return null;  // All puzzles solved
    }

    public void giveHint(Puzzle puzzle) {
        System.out.println(puzzle.getHint().getMessage());
    }
}
