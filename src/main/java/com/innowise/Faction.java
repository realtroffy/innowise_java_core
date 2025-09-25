package com.innowise;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CyclicBarrier;

public class Faction implements Runnable {

    private static final int MAX_PARTS_PER_NIGHT = 5;

    private final String name;
    private final ConcurrentLinkedQueue<Part> storage;
    private final CyclicBarrier barrier;
    private final int days;
    private final List<Part> myParts = new ArrayList<>();

    public Faction(String name, ConcurrentLinkedQueue<Part> storage, CyclicBarrier barrier, int days) {
        this.name = name;
        this.storage = storage;
        this.barrier = barrier;
        this.days = days;
    }

    @Override
    public void run() {
        try {
            for (int day = 1; day <= days; day++) {
                barrier.await();
                int taken = 0;
                for (int i = 0; i < MAX_PARTS_PER_NIGHT; i++) {
                    Part part = storage.poll();
                    if (part == null) {
                        break;
                    }
                    myParts.add(part);
                    taken++;
                }
                System.out.println("Night " + day + ": " + name +
                        " took " + taken + " parts (total collected: " + myParts.size() + ")");

                barrier.await();
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getArmyStrength() {
        int heads = 0;
        int torsos = 0;
        int hands = 0;
        int feet = 0;
        for (Part p : myParts) {
            switch (p) {
                case HEAD -> heads++;
                case TORSO -> torsos++;
                case HAND -> hands++;
                case FEET -> feet++;
            }
        }
        return Math.min(Math.min(heads, torsos), Math.min(hands/2, feet/2));
    }
}
