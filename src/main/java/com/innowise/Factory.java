package com.innowise;

import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CyclicBarrier;

public class Factory implements Runnable {
    private final ConcurrentLinkedQueue<Part> storage;
    private final Random random = new Random();
    private final CyclicBarrier barrier;
    private final int days;

    public Factory(ConcurrentLinkedQueue<Part> storage, CyclicBarrier barrier, int days) {
        this.storage = storage;
        this.barrier = barrier;
        this.days = days;
    }

    @Override
    public void run() {
        try {
            for (int day = 1; day <= days; day++) {
                int partsCount = random.nextInt(10);
                for (int i = 0; i < partsCount; i++) {
                    storage.add(Part.values()[random.nextInt(Part.values().length)]);
                }
                System.out.println("Day " + day + ": Factory produced " + partsCount + " parts");
                barrier.await();
                barrier.await();
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}
