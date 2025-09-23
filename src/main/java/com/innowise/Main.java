package com.innowise;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CyclicBarrier;

public class Main {

    private static final int PARTICIPANTS = 3;
    private static final int COUNT_DAYS = 100;

    public static void main(String[] args) throws InterruptedException {
        ConcurrentLinkedQueue<Part> storage = new ConcurrentLinkedQueue<>();
        CyclicBarrier barrier = new CyclicBarrier(PARTICIPANTS);

        Factory factory = new Factory(storage, barrier, COUNT_DAYS);
        Faction world = new Faction("World", storage, barrier, COUNT_DAYS);
        Faction wednesday = new Faction("Wednesday", storage, barrier, COUNT_DAYS);

        Thread factoryThread = new Thread(factory);
        Thread worldThread = new Thread(world);
        Thread wednesdayThread = new Thread(wednesday);

        factoryThread.start();
        worldThread.start();
        wednesdayThread.start();

        factoryThread.join();
        worldThread.join();
        wednesdayThread.join();

        int worldStrength = world.getArmyStrength();
        int wednesdayStrength = wednesday.getArmyStrength();

        System.out.println("RESULTS:");
        System.out.println("World built " + worldStrength + " robots");
        System.out.println("Wednesday built " + wednesdayStrength + " robots");

        if (worldStrength > wednesdayStrength) {
            System.out.println("World wins!");
        } else if (wednesdayStrength > worldStrength) {
            System.out.println("Wednesday wins!");
        } else {
            System.out.println("Draw!");
        }
    }
}