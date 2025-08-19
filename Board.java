import java.util.*;

public class Board {
    private final int size = 100;
    private Map<Integer, Integer> snakes = new HashMap<>();
    private Map<Integer, Integer> ladders = new HashMap<>();

    public Board() {
        snakes.put(99, 21);
        snakes.put(70, 55);
        ladders.put(3, 22);
        ladders.put(15, 45);
    }

    public int getNewPosition(int position) {
        if (snakes.containsKey(position)) return snakes.get(position);
        if (ladders.containsKey(position)) return ladders.get(position);
        return Math.min(position, size);
    }
}