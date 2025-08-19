package ui;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

public class ScoreChart {
    private LineChart<Number, Number> chart;
    private XYChart.Series<Number, Number> playerSeries;
    private XYChart.Series<Number, Number> botSeries;

    public ScoreChart() {
        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        chart = new LineChart<>(xAxis, yAxis);
        chart.setTitle("نمودار پیشرفت");

        playerSeries = new XYChart.Series<>();
        playerSeries.setName("بازیکن");

        botSeries = new XYChart.Series<>();
        botSeries.setName("کامپیوتر");

        chart.getData().addAll(playerSeries, botSeries);
    }

    public void update(int turn, int playerScore, int botScore) {
        playerSeries.getData().add(new XYChart.Data<>(turn, playerScore));
        botSeries.getData().add(new XYChart.Data<>(turn, botScore));
    }

    public void reset() {
        playerSeries.getData().clear();
        botSeries.getData().clear();
    }

    public LineChart<Number, Number> getChart() {
        return chart;
    }
}