public abstract class Player implements Animatable {
    protected String name;
    protected int position = 1;

    public Player(String name) {
        this.name = name;
    }

    public abstract void makeMove(GameController controller);

    public String getName() { return name; }
    public int getPosition() { return position; }
    public void setPosition(int pos) { this.position = pos; }
}