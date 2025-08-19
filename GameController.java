package logic;

import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ui.ScoreChart;
import ui.SoundPlayer;
import ui.ThemeManager;

public class GameController {

    private GoldenDice dice;
    private BotPlayer bot;
    private ScoreChart chart;
    private SoundPlayer sound;
    private ThemeManager theme;

    private int turnCount = 1;
    private int playerScore = 0;
    private int botScore = 0;

    public GameController(GoldenDice dice, BotPlayer bot, ScoreChart chart, SoundPlayer sound, ThemeManager theme) {
        this.dice = dice;
        this.bot = bot;
        this.chart = chart;
        this.sound = sound;
        this.theme = theme;
    }

    public void start(Stage stage) {
        VBox root = new VBox(10);

        Button rollButton = new Button("🎲 Roll Dice");
        ComboBox<String> themeSelector = new ComboBox<>();
        themeSelector.getItems().addAll("classic", "dark", "fantasy");
        themeSelector.setValue("classic");

        Scene scene = new Scene(root, 800, 600);
        if (theme == null) {
            theme = new ThemeManager(scene);
        }
        theme.apply("classic");

        themeSelector.setOnAction(e -> {
            String selected = themeSelector.getValue();
            theme.apply(selected);
        });

        rollButton.setOnAction(e -> {
            int rolled = dice.roll(turnCount);
            playerScore += rolled;

            bot.playTurn(rolled);
            botScore = bot.getScore();

            chart.update(turnCount, playerScore, botScore);
            sound.play("roll.wav");

            turnCount++;
        });

        LineChart<Number, Number> chartNode = chart.getChart();
        root.getChildren().addAll(themeSelector, rollButton, chartNode);

        stage.setTitle("🎮 Snake & Ladder – Enhanced");
        stage.setScene(scene);
        stage.show();
    }
}