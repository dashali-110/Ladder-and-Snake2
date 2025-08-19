import java.io.Serializable;
import java.util.List;

public class GameState implements Serializable {
    private List<Move> moves;

    public GameState(List<Move> moves) {
        this.moves = moves;
    }

    public List<Move> getMoves() {
        return moves;
    }
}