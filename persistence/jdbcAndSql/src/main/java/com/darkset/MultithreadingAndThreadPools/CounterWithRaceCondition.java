package com.darkset.MultithreadingAndThreadPools;

import java.util.concurrent.atomic.AtomicInteger;

public class CounterWithRaceCondition {
    int count = 0;
    AtomicInteger countSafe = new AtomicInteger();
    AtomicInteger getCountSafe  = new AtomicInteger(10);

    boolean result = getCountSafe.compareAndSet(10 , 20);
    private final Object lock = new Object();

    public void  increment(){
        synchronized (this) {
            count++;
        }
    }

    public void  incrementWithLockOnObject(){
        synchronized (lock) {
            count++;
        }
    }

    public void  incrementWithAtomicInteger(){
        countSafe.incrementAndGet();
    }

}
