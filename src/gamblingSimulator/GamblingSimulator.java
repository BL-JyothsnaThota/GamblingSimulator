package gamblingSimulator;

import java.util.Random;

public class GamblingSimulator {

    public static void main(String[] args) {

        int stake = 100;
        int bet = 1;

        Random random = new Random();
        boolean win = random.nextBoolean();

        if (win) {
            stake += bet;
            System.out.println("Gambler won the bet");
        } else {
            stake -= bet;
            System.out.println("Gambler lost the bet");
        }

        System.out.println("Current Stake: $" + stake);
    }
}

