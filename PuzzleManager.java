import java.util.List;

public class PuzzleManager {
    private List<Puzzle> puzzles;

    public PuzzleManager(List<Puzzle> puzzles) {
        this.puzzles = puzzles;
    }

    public boolean areAllPuzzlesSolved() {
        return puzzles.stream().allMatch(Puzzle::isSolved);
    }

    public Puzzle getNextPuzzle() {
        return puzzles.stream().filter(p -> !p.isSolved()).findFirst().orElse(null);
    }

    public void giveHint(Puzzle puzzle) {
        System.out.println(puzzle.getHint().getMessage());
    }

    public void resetPuzzles() {
        puzzles.forEach(p -> {
            p.setSolved(false);
            if (p instanceof SimplePuzzle) {
                ((SimplePuzzle) p).resetAttempts();
            }
        });
    }
}
