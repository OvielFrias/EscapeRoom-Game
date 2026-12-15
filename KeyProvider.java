public class KeyProvider {

    /** Each level's key has its own color: Task1 -> Blue, Task2 -> Red, ... */
    public String getKey(String taskName) {
        switch (taskName) {
            case "Task1":
                return "Blue";
            case "Task2":
                return "Red";
            case "Task3":
                return "Amber";
            case "Task4":
                return "Violet";
            case "Task5":
                return "Emerald";
            default:
                System.out.println("Task not recognized: " + taskName);
                return null;
        }
    }

    public String getKeyImagePath(String keyColor) {
        if (keyColor == null) {
            return null;
        }
        switch (keyColor) {
            case "Blue":
            case "Red":
            case "Amber":
            case "Violet":
            case "Emerald":
                return "Items/key.png";
            default:
                System.out.println("Key color not recognized: " + keyColor);
                return null;
        }
    }

    /** Builds the key item for a level, e.g. "Blue Key" for level 1. */
    public Item createKey(int level) {
        String color = getKey("Task" + level);
        if (color == null) {
            return null;
        }
        return new Item(color + " Key", ItemType.KEY, 1, getKeyImagePath(color))
                .withDescription("A " + color.toLowerCase() + " key. It should open this room's door.");
    }

    public String keyName(int level) {
        String color = getKey("Task" + level);
        return color == null ? null : color + " Key";
    }
}
