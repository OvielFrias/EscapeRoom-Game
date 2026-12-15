public class KeyProvider {

    public String getKey(String wallname) {
        String keyColor = null;

        // Determine the key color based on the task
        switch (wallname) {
            case "Task1":
                keyColor = "Blue";
                break;
            case "Task2":
                keyColor = "Red";
                break;
            case "Task3":
                keyColor = "Amber";
                break;
            case "Task4":
                keyColor = "Violet";
                break;
            case "Task5":
                keyColor = "Emerald";
                break;
            default:
                System.out.println("Task not recognized.");
                return null; 
        }

        return keyColor;
    }

    public String getKeyImagePath(String keyColor) {
        // Map each color to an image path
        switch (keyColor) {
            case "Blue":
                return "/resources/Items/key.png";
            case "Red":
                return "/resources/Items/key.png";
            case "Amber":
                return "/resources/Items/key.png";
            case "Violet":
                return "/resources/Items/key.png";
            case "Emerald":
                return "/resources/Items/key.png";
            default:
                System.out.println("Key color not recognized.");
                return null;
        }
    }
}
