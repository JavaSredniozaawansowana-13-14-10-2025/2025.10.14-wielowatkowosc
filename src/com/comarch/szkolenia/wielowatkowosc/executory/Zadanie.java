package com.comarch.szkolenia.wielowatkowosc.executory;

public class Zadanie implements Runnable {

    private int threadNo;

    public Zadanie(int threadNo) {
        this.threadNo = threadNo;
    }

    @Override
    public void run() {
        for(int i = 0; i < 1000; i++) {
            System.out.println("Watek: " + this.threadNo + " I: " + i);
        }
    }
}
