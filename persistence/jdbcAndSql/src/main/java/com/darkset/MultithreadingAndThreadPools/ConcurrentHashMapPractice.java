package com.darkset.MultithreadingAndThreadPools;

import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;

public class ConcurrentHashMapPractice {
    public static void main(String[] args) throws InterruptedException {
        Map<String , Integer> map = new ConcurrentHashMap<>();
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
        queue.put(100);
        int value = queue.take();
        map.putIfAbsent("vasya" ,2);
        map.computeIfAbsent("user", key -> 1);
        map.merge("user" , 1 , Integer::sum);


        Semaphore semaphore = new Semaphore(3);

        semaphore.acquire();

        try{
            // working
        } finally {
            semaphore.release();
        }

        ThreadLocal<Integer> local = ThreadLocal.withInitial(()->0 );
        local.set(100);
        System.out.println(local.get());

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println(cores);

        Thread.startVirtualThread(() -> {
            System.out.println("start virtual thread");
        });
    }
}
