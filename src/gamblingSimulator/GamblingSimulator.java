package gamblingSimulator;

import java.util.Random;

public class GamblingSimulator {

    public static void main(String[] args) {

        int stake = 100;
        int bet = 1;
        int winLimit = 150;
        int lossLimit = 50;

        Random random = new Random();

        while (stake > lossLimit && stake < winLimit) {

            if (random.nextBoolean()) {
                stake += bet;
            } else {
                stake -= bet;
            }
        }

        System.out.println("Gambling stopped for the day");
        System.out.println("Final Stake: $" + stake);
    }
}

