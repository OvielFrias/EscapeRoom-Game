import java.util.List;
import java.util.function.Consumer;

public class PuzzleManager {
    private List<Puzzle> puzzles;
    private Consumer<String> hintDisplayMethod;

    public PuzzleManager(List<Puzzle> puzzles, Consumer<String> hintDisplayMethod) {
        this.puzzles = puzzles;
        this.hintDisplayMethod = hintDisplayMethod;
    }

    public boolean areAllPuzzlesSolved() {
        return puzzles.stream().allMatch(Puzzle::isSolved);
    }

    public Puzzle getNextPuzzle() {
        return puzzles.stream().filter(p -> !p.isSolved()).findFirst().orElse(null);
    }

    public void giveHint(Puzzle puzzle) {
        hintDisplayMethod.accept(puzzle.hintProperty().get());
    }

    public void resetPuzzles() {
        puzzles.forEach(p -> {
            p.setSolved(false);
            p.updateHint();
            if (p instanceof SimplePuzzle) {
                ((SimplePuzzle) p).resetAttempts();
            }
        });
    }
}
