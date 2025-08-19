import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class GameSaver {
    public void save(GameState state, String filename) throws Exception {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(state);
        }
    }
}