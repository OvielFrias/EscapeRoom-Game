/**
 * A room has 4 walls linked in a circle, plus the items, puzzles and doors
 * that belong to that room.
 */
public class Room {
    private Wall wall1;
    private Wall wall2;
    private Wall wall3;
    private Wall wall4;

    // Used to keep track of the current wall
    private Wall current;

    private final Level level;
    private final int number;

    // Room 1 state
    private boolean stairsFixed;
    private SimplePuzzle safePuzzle;

    // Room 2 state
    private boolean flashlightFound;
    private CipherPuzzle paintingPuzzle;

    // Room 3 state
    private SimplePuzzle exitPuzzle;

    public Room(int number, Level level) {
        this.number = number;
        this.level = level;

        this.wall1 = new Wall("wall1", number);
        this.wall2 = new Wall("wall2", number);
        this.wall3 = new Wall("wall3", number);
        this.wall4 = new Wall("wall4", number);

        // Set the current starting wall to wall1
        this.current = this.wall1;

        // Connect the walls as a doubly-linked cyclic list
        this.wall1.setPrev(this.wall4);
        this.wall1.setNext(this.wall2);
        this.wall2.setPrev(this.wall1);
        this.wall2.setNext(this.wall3);
        this.wall3.setPrev(this.wall2);
        this.wall3.setNext(this.wall4);
        this.wall4.setPrev(this.wall3);
        this.wall4.setNext(this.wall1);

        // Set room wall images based on the room number
        this.setRoomWallImages(
            "Rooms/" + number + "/wall1.jpg",
            "Rooms/" + number + "/wall2.jpg",
            "Rooms/" + number + "/wall3.jpg",
            "Rooms/" + number + "/wall4.jpg"
        );

        setupRoomSpecificInteractions(number);
    }

    // Getter for the current wall
    public Wall getCurrent() {
        return this.current;
    }

    // Move to the right wall (next)
    public void moveRight() {
        current = current.getNext();
    }

    // Move to the left wall (previous)
    public void moveLeft() {
        current = current.getPrev();
    }

    // Getter for the current wall's image path
    public String getCurrentImagePath() {
        return this.current.getImagePath();
    }

    // Set images for the walls
    public void setRoomWallImages(String wallImage1, String wallImage2, String wallImage3, String wallImage4) {
        wall1.setImagePath(wallImage1);
        wall2.setImagePath(wallImage2);
        wall3.setImagePath(wallImage3);
        wall4.setImagePath(wallImage4);
    }

    public Wall getWall(int index) {
        switch (index) {
            case 1: return wall1;
            case 2: return wall2;
            case 3: return wall3;
            case 4: return wall4;
            default: throw new IllegalArgumentException("No wall " + index);
        }
    }

    public boolean isStairsFixed() {
        return stairsFixed;
    }

    public void setStairsFixed(boolean fixed) {
        this.stairsFixed = fixed;
    }

    public Puzzle getSafePuzzle() {
        return safePuzzle;
    }

    public Puzzle getPaintingPuzzle() {
        return paintingPuzzle;
    }

    public Puzzle getExitPuzzle() {
        return exitPuzzle;
    }

    // Dynamically set up room-specific items and interactions
    private void setupRoomSpecificInteractions(int number) {
        switch (number) {
            case 1:
                setupRoom1();
                break;
            case 2:
                setupRoom2();
                break;
            case 3:
                setupRoom3();
                break;
            default:
                System.out.println("No interactions defined for Room " + number);
                break;
        }
    }

    // ------------------------------------------------------------------
    // Room 1: the basement. Find planks and a hammer to fix the stairs,
    // solve the riddle on the wall safe to get the Blue key, climb out.
    // ------------------------------------------------------------------
    private void setupRoom1() {
        // Wall 1: wall safe with a riddle, and the broken staircase
        safePuzzle = new SimplePuzzle(
            "A small metal safe is set into the wall. Engraved on its door:\n\n"
                + "\"I speak without a mouth and hear without ears.\n"
                + "I have no body, but I come alive with the wind. What am I?\"",
            "Echo",
            "Shout into an empty basement and listen.",
            "It's the sound that comes back to you. It starts with E.");
        safePuzzle.setOnSolved(() -> {
            level.say("The safe clicks open. There's a key inside!");
            wall1.addPickupSized("blueKey", "Items/key.png", 228, 222, 56,
                ActionHandler.pickupInteraction(level, level.getKeyProvider().createKey(1),
                    "You took the Blue key from the safe."));
        });
        wall1.addHotspot("safe", 200, 195, 115, 115, "Wall safe",
            e -> {
                if (safePuzzle.isSolved()) {
                    level.say("The safe is open.");
                } else {
                    level.openPuzzle(safePuzzle, null);
                }
            });
        wall1.addHotspot("stairs", 400, 60, 230, 380, "Staircase",
            ActionHandler.stairsInteraction(this, level));

        // Wall 2: a pile of planks
        wall2.addPickup("planks", "Buttons/planks.png", 375, 307, 1.2,
            ActionHandler.pickupInteraction(level, ItemProvider.planks(), "You collected planks."));

        // Wall 3: a hammer
        wall3.addPickup("hammer", "Buttons/hammer.png", 470, 172, 0.49,
            ActionHandler.pickupInteraction(level, ItemProvider.hammer(), "You collected a hammer."));

        // Wall 4: the workbench has a note with hints
        wall4.addHotspot("workbench", 20, 280, 250, 170, "Workbench",
            e -> level.say("A dusty workbench. A note is pinned to it:\n"
                + "\"The stairs gave out again. There are planks by the pipe and a hammer near the picture. "
                + "The safe's riddle is the same as always.\""));
        wall4.addHotspot("smallWindow", 180, 160, 130, 50, "Window",
            e -> level.say("A tiny window near the ceiling. Too small to climb through."));
    }

    // ------------------------------------------------------------------
    // Room 2: the study. Find a flashlight in the bookshelf, use it to read
    // the code behind the painting, and get the Red key for the door.
    // ------------------------------------------------------------------
    private void setupRoom2() {
        String secret = "SHADOW";
        paintingPuzzle = new CipherPuzzle(CipherPuzzle.caesarShift(secret, 3), secret,
                "Flashlight", level.getInventory());
        paintingPuzzle.setOnSolved(() -> {
            level.say("A brick behind the painting slides loose. There's a key behind it!");
            wall3.addPickupSized("redKey", "Items/key.png", 228, 280, 56,
                ActionHandler.pickupInteraction(level, level.getKeyProvider().createKey(2),
                    "You took the Red key."));
        });

        // Wall 1: the door out and a bookshelf
        wall1.addHotspot("door", 105, 195, 110, 210, "Door",
            ActionHandler.doorInteraction(level, level.getKeyProvider().keyName(2)));
        wall1.addHotspot("bookshelf", 410, 76, 240, 354, "Bookshelf",
            e -> {
                if (!flashlightFound) {
                    flashlightFound = true;
                    level.say("Behind a row of old books you find a flashlight.");
                    level.getInventory().addItem(ItemProvider.flashlight());
                } else {
                    level.say("Just dusty books.");
                }
            });

        // Wall 2: windows
        wall2.addHotspot("windowLeft", 120, 110, 190, 150, "Window",
            e -> level.say("The window is boarded up from the outside. No way out here."));
        wall2.addHotspot("windowRight", 410, 110, 180, 150, "Window",
            e -> level.say("This one is boarded up too. It's pitch black outside."));

        // Wall 3: the painting with the coded message, and a tiny door
        wall3.addHotspot("painting", 195, 115, 130, 150, "Painting",
            e -> {
                if (paintingPuzzle.isSolved()) {
                    level.say("The painting hangs crooked now. Nothing else behind it.");
                } else if (!paintingPuzzle.hasRequiredItem()) {
                    level.say("You lift the painting. Something is scratched into the wall behind it, "
                        + "but it's too dark to read.");
                } else {
                    level.say("You shine the flashlight behind the painting.");
                    level.openPuzzle(paintingPuzzle, null);
                }
            });
        wall3.addHotspot("tinyDoor", 598, 200, 46, 170, "Tiny door",
            e -> level.say("A tiny door. Far too small to crawl through, but you can feel a draft."));
    }

    // ------------------------------------------------------------------
    // Room 3: the cell. The exit door asks for the colors of the keys
    // you found, in order.
    // ------------------------------------------------------------------
    private void setupRoom3() {
        KeyProvider keys = level.getKeyProvider();
        String answer = keys.getKey("Task1") + " " + keys.getKey("Task2");
        exitPuzzle = new SimplePuzzle(
            "The exit door has a lock with a row of colored buttons and a brass plate:\n\n"
                + "\"Press the colors of the keys that brought you here, in the order you found them.\"\n"
                + "(Type the colors, separated by spaces.)",
            answer,
            "The order matters.",
            "Think back: what color was the key from the safe, and the one behind the painting?");
        exitPuzzle.setOnSolved(() -> level.say("The lock clicks and the heavy door swings open..."));

        // Wall 1: the cell door you came through and two barred windows
        wall1.addHotspot("cellDoor", 310, 184, 120, 216, "Cell door",
            e -> level.say("The cell door slammed shut behind you. It won't budge."));
        wall1.addHotspot("windowLeft", 155, 115, 60, 130, "Barred window",
            e -> level.say("Scratched into the window frame: "
                + "\"The way out remembers the keys that brought you here.\""));
        wall1.addHotspot("windowRight", 505, 115, 60, 130, "Barred window",
            e -> level.say("Through the bars you can see the moon. Almost free."));

        // Wall 4: the exit
        wall4.addHotspot("exitDoor", 300, 175, 85, 205, "Exit door",
            e -> {
                if (exitPuzzle.isSolved()) {
                    level.complete();
                } else {
                    level.openPuzzle(exitPuzzle, () -> {
                        if (exitPuzzle.isSolved()) {
                            level.say("You step through the door into the night air.");
                            level.complete();
                        }
                    });
                }
            });
    }

} // end of class
