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

        // Return the key color without printing anything
        return keyColor;
    }
} // end of class

