package logic;

import java.util.Random;

public class GoldenDice {
    private Random random = new Random();

    public int roll(int turn) {
        if (turn % 5 == 0) {
            return 6; // تاس طلایی در هر ۵ نوبت
        }
        return random.nextInt(6) + 1;
    }
}