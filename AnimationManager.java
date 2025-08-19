import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.util.Duration;

public class AnimationManager {
    public void animateMove(Move move) {
        Node token = getTokenForPlayer(move.getPlayer());
        TranslateTransition transition = new TranslateTransition(Duration.seconds(0.5), token);
        transition.setToX((move.getNewPosition() % 10) * 50);
        transition.setToY((move.getNewPosition() / 10) * 50);
        transition.play();
    }

    private Node getTokenForPlayer(Player player) {
        return new javafx.scene.shape.Circle(10); // فقط برای مثال
    }
}