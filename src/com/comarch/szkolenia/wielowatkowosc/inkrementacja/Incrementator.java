package com.comarch.szkolenia.wielowatkowosc.inkrementacja;

public class Incrementator implements Runnable {
    @Override
    public void run() {
        for(int i = 0; i < 1000; i++) {
            /*synchronized (App.lock) {
                App.counter++;
            }*/
            increment();
        }
    }

    public synchronized void increment() {
        App.counter++;
    }
}
