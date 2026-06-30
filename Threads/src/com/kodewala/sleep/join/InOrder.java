package com.kodewala.sleep.join;

class PrintNumbers {

    void printNumber() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Number " + i + Thread.currentThread().getName());
        }
    }
}

class NumberThread extends Thread {

    PrintNumbers printNumbers;

    public NumberThread(PrintNumbers printNumbers) {
        this.printNumbers = printNumbers;
    }

    @Override
    public void run() {
        printNumbers.printNumber();
    }
}

public class InOrder {

    public static void main(String[] args) {

        PrintNumbers obj1 = new PrintNumbers();
        NumberThread thread1 = new NumberThread(obj1);
        thread1.start();

        PrintNumbers obj2 = new PrintNumbers();
        NumberThread thread2 = new NumberThread(obj2);
        thread2.start();
    }
}