package com.darkset.MultithreadingAndThreadPools;

import java.util.concurrent.*;

public class ExecutorServicePractice {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        ExecutorService executorCachedPool = Executors.newCachedThreadPool();
        ExecutorService executorWithSettings = new ThreadPoolExecutor(2 , 4 , 60 , TimeUnit.MILLISECONDS , new ArrayBlockingQueue<>(7) , new ThreadPoolExecutor.AbortPolicy());

        for (int i = 0; i < 10; i++) {
            Future<?> future =executor.submit(()->{
                System.out.println(Thread.currentThread().getName());
            });
            executor.execute(()-> {
                System.out.println(Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}
