package com.darkset.MultithreadingAndThreadPools;

public class PracticeWithThreads {
    public static void main(String[] args) throws InterruptedException {
//        Thread thread1 = new Thread(new TestTask());
//
//        thread1.start();
//
//        Thread thread2 = new Thread(() -> System.out.println("make something there too ..."));
//
//        thread2.start();
//
//
//
//        thread1.join();
//        thread2.join();

        CounterWithRaceCondition counter = new CounterWithRaceCondition();

        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        Thread thread4 = new Thread(() ->{
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        thread3.start();
        thread4.start();

        thread3.join();
        thread4.join();

        System.out.println(counter.count);
    }
}
