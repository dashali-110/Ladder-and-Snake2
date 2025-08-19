package logic;

public class BotPlayer {
    private int score = 0;
    private int lastRoll = 0;
    private String difficulty;

    public BotPlayer(String difficulty) {
        this.difficulty = difficulty;
    }

    public void playTurn(int playerRoll) {
        if (difficulty.equals("easy")) {
            lastRoll = (int)(Math.random() * 6) + 1;
        } else {
            lastRoll = playerRoll <= 3 ? 6 : 1;
        }
        score += lastRoll;
    }

    public int getScore() {
        return score;
    }

    public int getLastRoll() {
        return lastRoll;
    }
}