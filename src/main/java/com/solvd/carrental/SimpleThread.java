package com.solvd.carrental;

public class SimpleThread extends Thread {

    private String threadName;

    public SimpleThread(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        System.out.println("Thread started: " + threadName);
        System.out.println("Thread finished: " + threadName);
    }
}