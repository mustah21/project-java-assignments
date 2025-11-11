package Task2;

import java.util.Random;

public class Age {
    final int ITERATIONS = 1000;
    final int MAXAGE = 25;

    int[][] ageDistribution = {
            {20, 19},
            {40, 20},
            {60, 21},
            {88, 22},
            {92, 23},
            {96, 24},
            {100, MAXAGE},
    };

    void randomAge() {
        Random rand = new Random();
        int[] generatedAges = new int[MAXAGE + 1];
        for (int i = 0; i < ITERATIONS; i++) {
            int x = rand.nextInt(100) + 1;
            int j = 0;
            while (x > ageDistribution[j][0]) j++;
            generatedAges[ageDistribution[j][1]]++;
        }

        for (int i = 18; i <= MAXAGE; i++) {
            if (generatedAges[i] != 0) {
                double percentage = ((double) generatedAges[i] / (double) ITERATIONS) * 100;
                System.out.println(i + " age: repeated " + generatedAges[i]
                        + " times and the percentage share is " + percentage + "%");
            }
        }
    }


    public static void main(String[] args) {
        Age a = new Age();
        a.randomAge();
    }
}
