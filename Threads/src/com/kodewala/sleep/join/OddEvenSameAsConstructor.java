package com.kodewala.sleep.join;

class PrintNumbersOddEven {

    void printOddEven() {

        for (int i = 1; i < 20; i++) {

            if (i % 2 == 0) {
                System.out.println("Even Number : " + i +
                        " printed by " + Thread.currentThread().getName());
            } else {
                System.out.println("Odd Number : " + i +
                        " printed by " + Thread.currentThread().getName());
            }

        }
    }
}

class PrinterThread extends Thread {

    PrintNumbersOddEven pri;

    public PrinterThread(PrintNumbersOddEven pri) {
        this.pri = pri;
    }

    @Override
    public void run() {
        pri.printOddEven();
    }
}

public class OddEvenSameAsConstructor {

    public static void main(String[] args) {

        PrintNumbersOddEven pri = new PrintNumbersOddEven();

        PrinterThread t1 = new PrinterThread(pri);
        PrinterThread t2 = new PrinterThread(pri);

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();
    }
}