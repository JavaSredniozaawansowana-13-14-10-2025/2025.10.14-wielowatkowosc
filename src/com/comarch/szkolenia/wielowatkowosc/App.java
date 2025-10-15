package com.comarch.szkolenia.wielowatkowosc;

public class App {
    public static void main(String[] args) {
        Watek watek1 = new Watek(1);
        Watek watek2 = new Watek(2);
        Watek watek3 = new Watek(3);
        Watek watek4 = new Watek(4);
        Watek watek5 = new Watek(5);

        watek1.start();
        watek2.start();
        watek3.start();
        watek4.start();
        watek5.start();

        LepszyWatek lepszyWatek1 = new LepszyWatek(1);
        LepszyWatek lepszyWatek2 = new LepszyWatek(2);
        LepszyWatek lepszyWatek3 = new LepszyWatek(3);

        new Thread(lepszyWatek1).start();
        new Thread(lepszyWatek2).start();
        new Thread(lepszyWatek3).start();

        System.out.println("Hello from main thread!");
        System.out.println("Main thread finished!");
    }
}
