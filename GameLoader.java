import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class GameLoader {
    public GameState load(String filename) throws Exception {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (GameState) in.readObject();
        }
    }
}