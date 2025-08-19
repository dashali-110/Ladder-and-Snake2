import java.io.Serializable;

public class Move implements Serializable {
    private Player player;
    private int dice;
    private int newPosition;

    public Move(Player player, int dice, int newPosition) {
        this.player = player;
        this.dice = dice;
        this.newPosition = newPosition;
    }

    public Player getPlayer() { return player; }
    public int getDice() { return dice; }
    public int getNewPosition() { return newPosition; }
}