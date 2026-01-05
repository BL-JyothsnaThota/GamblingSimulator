package gamblingSimulator;

import java.util.Random;

public class GamblingSimulator {

    public static void main(String[] args) {

        int maxWin = Integer.MIN_VALUE;
        int maxLoss = Integer.MAX_VALUE;
        int luckiestDay = 0;
        int unluckiestDay = 0;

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

            if (dailyResult > maxWin) {
                maxWin = dailyResult;
                luckiestDay = day;
            }

            if (dailyResult < maxLoss) {
                maxLoss = dailyResult;
                unluckiestDay = day;
            }
        }

        System.out.println("Luckiest Day: Day " + luckiestDay);
        System.out.println("Unluckiest Day: Day " + unluckiestDay);
    }
}

