package com.kodewala.sleep.join;

class Task {

    void printEvenNumber() {
        for (int i = 0; i < 20; i++) {
            if (i % 2 == 0) {
                System.out.println("Even Number " + i +Thread.currentThread().getName());
            }
        }
    }

    void printOddNumber() {
        for (int i = 0; i < 20; i++) {
            if (i % 2 != 0) {
                System.out.println("Odd Number " + i +Thread.currentThread().getName());
            }
        }
    }
}

class OddThread extends Thread {
    Task task;    //ex-> String name

    public OddThread(Task task) {
        this.task = task;
    }

    @Override
    public void run() {
        task.printOddNumber();
    }
}

class EvenThread extends Thread {
    Task task;

    public EvenThread(Task task) {
        this.task = task;
    }

    @Override
    public void run() {
        task.printEvenNumber();
    }
}

public class OddEvenUsingConstructor {

    public static void main(String[] args) {

        Task task = new Task();

        OddThread oddThread = new OddThread(task);
        EvenThread evenThread = new EvenThread(task);

        oddThread.start();
        evenThread.start();
    }
}