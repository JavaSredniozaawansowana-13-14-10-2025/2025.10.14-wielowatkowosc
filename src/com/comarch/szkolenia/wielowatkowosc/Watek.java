package com.comarch.szkolenia.wielowatkowosc;

public class Watek extends Thread {

    private int threadNo;

    public Watek(int threadNo) {
        this.threadNo = threadNo;
    }

    @Override
    public void run() {
        for(int i = 0; i < 1000; i++) {
            System.out.println("i: " + i + " z wątku: " + threadNo);
        }
    }
}
