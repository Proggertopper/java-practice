package com.darkset.MultithreadingAndThreadPools;

public class Deadlock {

    public static void main(String[] args) throws InterruptedException {
        Object lock1 = new Object();
        Object lock2 = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (lock1){
                synchronized (lock2){
                    System.out.println("Thread 1");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized(lock2){
                synchronized(lock1){
                    System.out.println("Thread 2");
                }
            }
        });

        t1.start();
        t2.start();

    }
}
