package com.comarch.szkolenia.wielowatkowosc.pi;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class App {
    public static void main(String[] args) {
        int allPoints = 2000000000;
        int circlePoints = 0;
        Random random = new Random();

        long timeStart = System.currentTimeMillis();

        for (int i = 0; i < allPoints; i++) {
            double x = random.nextDouble() * 2 - 1;
            double y = random.nextDouble() * 2 - 1;
            if(x*x + y*y <= 1) {
                circlePoints++;
            }
        }

        double pi = (4.0 * circlePoints) / (double) allPoints;

        long timeEnd = System.currentTimeMillis();
        System.out.println("Estimated value of Pi: " + pi);
        System.out.println("Time taken: " + (timeEnd - timeStart) + " ms");
    }
}
