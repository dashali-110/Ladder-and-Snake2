import java.util.List;

public class HistoryManager {
    public void printHistory(List<Move> moves) {
        for (Move move : moves) {
            System.out.println(move.getPlayer().getName() + " rolled " + move.getDice() +
                    " and moved to " + move.getNewPosition());
        }
    }
}