package com.solvd.carrental;

public class RunnableThread implements Runnable {

    private String threadName;

    public RunnableThread(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        System.out.println("Runnable thread started: " + threadName);
        System.out.println("Runnable thread finished: " + threadName);
    }
}