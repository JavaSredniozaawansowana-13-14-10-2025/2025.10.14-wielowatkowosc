package com.comarch.szkolenia.wielowatkowosc.pi;

import java.util.Random;

public class PointsGenerator implements Runnable {
    private final int pointsToGenerate;

    public PointsGenerator(int pointsToGenerate) {
        this.pointsToGenerate = pointsToGenerate;
    }

    @Override
    public void run() {
        int circlePoints = 0;
        Random random = new Random();

        for (int i = 0; i < this.pointsToGenerate; i++) {
            double x = random.nextDouble() * 2 - 1;
            double y = random.nextDouble() * 2 - 1;
            if(x*x + y*y <= 1) {
                circlePoints++;
            }
        }

        synchronized (App2.partialResults) {
            App2.partialResults.add(circlePoints);
        }
    }
}
