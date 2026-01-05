package gamblingSimulator;

import java.util.Random;

public class GamblingSimulator {

    public static void main(String[] args) {

        int daysWon = 0;
        int daysLost = 0;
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

            int dailyResult = stake - 100;
            totalAmount += dailyResult;

            if (dailyResult > 0)
                daysWon++;
            else
                daysLost++;
        }

        System.out.println("Days Won: " + daysWon);
        System.out.println("Days Lost: " + daysLost);
        System.out.println("Total Amount: " + totalAmount);
    }
}

