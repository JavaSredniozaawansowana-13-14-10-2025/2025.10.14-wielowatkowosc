package com.comarch.szkolenia.wielowatkowosc.executory;

import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class App {
    public static void main(String[] args) {
        /*ExecutorService singleExecutor = Executors.newSingleThreadExecutor();

        singleExecutor.submit(new Zadanie(1));
        singleExecutor.submit(new Zadanie(2));
        singleExecutor.submit(new Zadanie(3));
        singleExecutor.submit(new Zadanie(4));
        singleExecutor.submit(new Zadanie(5));
        singleExecutor.submit(new Zadanie(6));

        singleExecutor.shutdown();*/

        /*ExecutorService multiExecutor = Executors.newFixedThreadPool(4);

        multiExecutor.submit(new Zadanie(1));
        multiExecutor.submit(new Zadanie(2));
        multiExecutor.submit(new Zadanie(3));
        multiExecutor.submit(new Zadanie(4));
        multiExecutor.submit(new Zadanie(5));
        multiExecutor.submit(new Zadanie(6));
        multiExecutor.submit(new Zadanie(7));

        multiExecutor.shutdown();*/

        ScheduledExecutorService scheduledExecutorService =
                Executors.newScheduledThreadPool(4);

        scheduledExecutorService.schedule(new Zadanie(1), 0, TimeUnit.SECONDS);
        scheduledExecutorService.schedule(new Zadanie(2), 0, TimeUnit.SECONDS);
        scheduledExecutorService.schedule(new Zadanie(3), 10, TimeUnit.SECONDS);
        scheduledExecutorService.schedule(new Zadanie(4), 30, TimeUnit.SECONDS);
        scheduledExecutorService.schedule(new Zadanie(5), 15, TimeUnit.SECONDS);
        scheduledExecutorService.schedule(new Zadanie(6), 20, TimeUnit.SECONDS);

        scheduledExecutorService.shutdown();
    }
}
