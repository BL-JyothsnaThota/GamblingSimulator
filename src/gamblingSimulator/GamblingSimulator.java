package gamblingSimulator;

import java.util.Random;

public class GamblingSimulator {

    public static void main(String[] args) {

        int totalAmount = 0;
        Random random = new Random();

        for (int day = 1; day <= 20; day++) {

            int stake = 100;

            while (stake > 50 && stake < 150) {
                if (random.nextBoolean()) {
                    stake++;
                } else {
                    stake--;
                }
            }

            totalAmount += (stake - 100);
        }

        if (totalAmount > 0) {
            System.out.println("Gambler continues next month 👍");
        } else {
            System.out.println("Gambler stops gambling 👎");
        }
    }
}

