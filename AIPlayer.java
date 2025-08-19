public class AIPlayer extends Player {
    public AIPlayer(String name) {
        super(name);
    }

    @Override
    public void makeMove(GameController controller) {
        controller.rollDiceAndMove();
    }
}