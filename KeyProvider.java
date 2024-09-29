

public class KeyProvider {


    public String getKey(String task) {
        String keyColor = null;

        switch (task) {
            case "Task1":
                keyColor = "Blue";  
                System.out.println("You completed Task1 and got a Blue key!");
                break;
            case "Task2":
                keyColor = "Red";  
                System.out.println("You completed Task2 and got a Red key!");
                break;
            case "Task3":
                keyColor = "Amber";  
                System.out.println("You completed Task3 and got an Amber key!");
                break;
            case "Task4":
                keyColor = "Violet";  
                System.out.println("You completed Task4 and got a Violet key!");
                break;
            case "Task5":
                keyColor = "Emerald";  
                System.out.println("You completed Task5 and got an Emerald key!");
                break;
            default:
                System.out.println("Task not recognized.");
        }

        return keyColor;
    }
}
