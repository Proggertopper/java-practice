package com.darkset.MultithreadingAndThreadPools;

public class TestTask implements Runnable{
    @Override
    public void run() {
        try {
            Thread.sleep(2000);
            System.out.println("Doing something there ...");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
