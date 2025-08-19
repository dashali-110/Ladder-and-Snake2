import javafx.application.Application;
import javafx.stage.Stage;
import logic.GoldenDice;
import logic.BotPlayer;
import ui.ScoreChart;
import ui.SoundPlayer;
import ui.ThemeManager;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        // ساخت آیتم‌های خلاقانه
        GoldenDice dice = new GoldenDice();
        BotPlayer bot = new BotPlayer("easy");
        ScoreChart chart = new ScoreChart();
        SoundPlayer sound = new SoundPlayer();
        ThemeManager theme = null; // مقداردهی در GameController با scene

        // ارسال آیتم‌ها به کنترلر
        GameController controller = new GameController(dice, bot, chart, sound, theme);
        controller.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}