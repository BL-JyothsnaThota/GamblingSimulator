package gamblingSimulator;

import java.util.Random;

public class GamblingSimulator {

    public static void main(String[] args) {

        int totalAmount = 0;
        int days = 20;

        Random random = new Random();

        for (int day = 1; day <= days; day++) {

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

            System.out.println("Day " + day + " result: " + dailyResult);
        }

        System.out.println("Total Amount after 20 days: " + totalAmount);
    }
}

