# Escape the Room

A point-and-click escape room game written in **Java** with **JavaFX**.
Look around three rooms, collect items, solve puzzles, and get out before the clock hits zero.

![Main menu](docs/screenshots/01-main-menu.png)

## How to play

Use the arrows to turn and face each wall of the room. Hover over the picture to find things you can
click (they light up), pick up items, and click items in your inventory to inspect them.
Each room has its own countdown. Run out of time and you have to try the room again.

| Room | Goal |
| --- | --- |
| **1 · The Basement** | Collect planks and a hammer to fix the broken stairs, and solve the riddle on the wall safe to get the Blue key. |
| **2 · The Study** | Search the bookshelf for a flashlight, then use it to read the coded message hidden behind the painting. |
| **3 · The Cell** | Open the exit door's color lock. The answer comes from the rooms you've already escaped. |

When you escape, your total time is ranked on a local leaderboard.

| | |
| --- | --- |
| ![Room 1](docs/screenshots/02-room1.png) | ![Riddle on the wall safe](docs/screenshots/03-safe-puzzle.png) |
| ![Room 2](docs/screenshots/05-room2.png) | ![Cipher puzzle](docs/screenshots/06-cipher-puzzle.png) |

![Victory screen](docs/screenshots/08-victory.png)

## Features

- Four-wall rooms built as a circular doubly linked list of `Wall` objects
- Inventory with item sprites, stacking quantities and inspectable items
- Puzzle system (`Puzzle` → `SimplePuzzle`, `CipherPuzzle`) with hints that get more specific after wrong attempts
- Background countdown timer on its own thread, with a ticking warning for the last 30 seconds
- Level settings (name, intro text, time limit) loaded from JSON with Jackson
- Music for the menu, levels, leaderboard and victory
- Leaderboard saved to `leaderboard.txt`
- Automated playthrough test that plays all three rooms by clicking through the UI

## Running it

You need a **JDK 17 or newer**.

**Windows:** the JavaFX SDK is included in the repo, so just double-click `runEscapeRoom.bat`, or run:

```bat
runEscapeRoom.bat
```

With [Apache Ant](https://ant.apache.org/) installed you can also run `ant run`.

**macOS / Linux:** download the [JavaFX SDK](https://gluonhq.com/products/javafx/) for your platform, then:

```sh
JAVAFX_LIB=/path/to/javafx-sdk-21/lib ./run.sh
```

### Tests

`test/PlaythroughTest.java` starts the game and plays it from the main menu to the leaderboard,
checking the game state along the way. It covers solving every puzzle, the wrong answers, the locked doors,
the timer running out and saving a score.

```bat
test\run-tests.bat
```

On macOS / Linux: `JAVAFX_LIB=/path/to/javafx-sdk/lib test/run-tests.sh`

## Project layout

| File | What it does |
| --- | --- |
| `EscapeRoomJFX.java` | Entry point; creates the window |
| `GameManager.java` | Switches screens, plays music, moves between levels, adds up total time |
| `MainMenu.java`, `Leaderboard.java` | Menu and leaderboard screens |
| `Level.java` | One level's screen: room view, inventory, messages, timer, pop-up panels |
| `Room.java` | Builds a room's walls and sets up its items, puzzles and doors |
| `Wall.java` | A wall picture plus its clickable spots and items |
| `ActionHandler.java` | Click handlers: picking up items, doors, turning, fixing the stairs |
| `Inventory.java`, `InventoryDisplay.java`, `Item.java`, `ItemType.java`, `ItemProvider.java`, `KeyProvider.java` | Items and inventory |
| `Puzzle.java`, `SimplePuzzle.java`, `CipherPuzzle.java` | Puzzles |
| `TimeCounter.java` | Countdown timer |
| `resources/` | Room art, item sprites, music, level JSON and the stylesheet |

## Credits

Started as a team project for CS 371 (Software Development) at New Mexico State University in Fall 2024, by
[OvielFrias](https://github.com/OvielFrias), [edgar-ochoa](https://github.com/edgar-ochoa),
[Adonis7575](https://github.com/Adonis7575), [cfritz0](https://github.com/cfritz0) and
[Erosi02](https://github.com/Erosi02). The full commit history from the team repository is kept here.

Finished by OvielFrias: rooms 2 and 3, the puzzle integration, timer and game-over handling, the leaderboard,
the victory screen, the UI styling and bug fixes.
