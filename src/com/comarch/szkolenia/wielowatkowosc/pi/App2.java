package com.comarch.szkolenia.wielowatkowosc.pi;

import java.util.ArrayList;
import java.util.List;

public class App2 {
    public final static List<Integer> partialResults = new ArrayList<>();

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        Thread t1 = new Thread(new PointsGenerator(800000000));
        Thread t2 = new Thread(new PointsGenerator(800000000));
        Thread t3 = new Thread(new PointsGenerator(800000000));
        Thread t4 = new Thread(new PointsGenerator(800000000));
        Thread t5 = new Thread(new PointsGenerator(800000000));
        Thread t6 = new Thread(new PointsGenerator(800000000));
        Thread t7 = new Thread(new PointsGenerator(800000000));
        Thread t8 = new Thread(new PointsGenerator(800000000));
        Thread t9 = new Thread(new PointsGenerator(800000000));
        Thread t10 = new Thread(new PointsGenerator(800000000));
        Thread t11 = new Thread(new PointsGenerator(800000000));
        Thread t12 = new Thread(new PointsGenerator(800000000));
        Thread t13 = new Thread(new PointsGenerator(800000000));
        Thread t14 = new Thread(new PointsGenerator(800000000));
        Thread t15 = new Thread(new PointsGenerator(800000000));

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
        t7.start();
        t8.start();
        t9.start();
        t10.start();
        t11.start();
        t12.start();
        t13.start();
        t14.start();
        t15.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
            t6.join();
            t7.join();
            t8.join();
            t9.join();
            t10.join();
            t11.join();
            t12.join();
            t13.join();
            t14.join();
            t15.join();
        } catch (InterruptedException e) {
            System.out.println("Threads interrupted!");
        }

        long allCirclePoints = 0;
        for (int partialResult : partialResults) {
            allCirclePoints += partialResult;
        }

        double pi = (4.0 * allCirclePoints) / (15.0 * 800000000.0);

        long endTime = System.currentTimeMillis();

        System.out.println(pi);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
    }
}
