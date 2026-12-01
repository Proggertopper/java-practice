package com.darkset.MultithreadingAndThreadPools;

import java.util.concurrent.locks.ReentrantLock;

class Counter {

    private final ReentrantLock lock = new ReentrantLock();

    private int count = 0;

    public void increment() {

        lock.lock();

        try {
            count++;
        } finally {
            lock.unlock();
        }
    }
}
