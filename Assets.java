import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import javafx.scene.image.Image;

/**
 * Loads images and sounds from the resources folder.
 * Looks in the working directory first (running from the project folder),
 * then on the classpath (running from the built jar / bin folder).
 */
public final class Assets {

    private Assets() {}

    public static Image image(String path) {
        File file = new File("resources/" + path);
        if (file.exists()) {
            try (InputStream in = new FileInputStream(file)) {
                return new Image(in);
            } catch (IOException e) {
                System.out.println("Could not read image " + file + ": " + e.getMessage());
            }
        }
        InputStream in = Assets.class.getResourceAsStream("/resources/" + path);
        if (in != null) {
            return new Image(in);
        }
        System.out.println("Image not found: resources/" + path);
        return null;
    }

    /** Returns a URI string for a media file, or null if it can't be found. */
    public static String mediaUri(String path) {
        File file = new File("resources/" + path);
        if (file.exists()) {
            return file.toURI().toString();
        }
        URL url = Assets.class.getResource("/resources/" + path);
        if (url != null) {
            return url.toExternalForm();
        }
        System.out.println("Sound not found: resources/" + path);
        return null;
    }

    public static File file(String path) {
        return new File("resources/" + path);
    }
}
