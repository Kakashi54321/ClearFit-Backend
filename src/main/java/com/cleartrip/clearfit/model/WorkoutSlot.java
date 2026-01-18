package com.cleartrip.clearfit.model;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class WorkoutSlot {
    private final String centerName;
    private final String workoutType;
    private final int startTime;
    private final int endTime;
    private final int totalSeats;
    private final AtomicInteger availableSeats;
    private final Set<String> bookedUsers;
    private final List<SlotObserver> observers;
    private final ReentrantLock lock = new ReentrantLock();

    public WorkoutSlot(String centerName, String workoutType, int startTime, int endTime, int totalSeats) {
        this.centerName = centerName;
        this.workoutType = workoutType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalSeats = totalSeats;
        this.availableSeats = new AtomicInteger(totalSeats);
        this.bookedUsers = new HashSet<>();
        this.observers = new ArrayList<>();
    }

    public String getWorkoutType() { return workoutType; }
    public String getCenterName() { return centerName; }
    public int getStartTime() { return startTime; }
    public int getEndTime() { return endTime; }
    public int getAvailableSeats() { return availableSeats.get(); }
    public int getTotalSeats() { return totalSeats; }


    public boolean book(String user) {
        lock.lock();
        try {
            if (availableSeats.get() > 0) {
                bookedUsers.add(user);
                availableSeats.decrementAndGet();
                System.out.println("[BOOK] User '" + user + "' booked slot at " + centerName +
                        " for " + workoutType + " (" + startTime + "-" + endTime + "). Seats left: " + availableSeats);
                return true;
            }
            System.out.println("[BOOK FAILED] User '" + user + "' could not book slot at " + centerName +
                    " for " + workoutType + " (" + startTime + "-" + endTime + "). No seats available.");
            return false;
        } finally {
            lock.unlock();
        }
    }

    public boolean cancel(String user) {
        lock.lock();
        try {
            if (bookedUsers.remove(user)) {
                availableSeats.incrementAndGet();
                System.out.println("[CANCEL] User '" + user + "' cancelled booking at " + centerName +
                        " for " + workoutType + " (" + startTime + "-" + endTime + "). Seats now: " + availableSeats);
                notifyObservers();
                return true;
            }
            System.out.println("[CANCEL FAILED] User '" + user + "' had no booking to cancel at " + centerName +
                    " for " + workoutType + " (" + startTime + "-" + endTime + ").");
            return false;
        } finally {
            lock.unlock();
        }
    }

    public void addObserver(SlotObserver observer, String userName) {
        System.out.println("Adding " + userName + " to Notify");
        observers.add(observer);
    }

    private void notifyObservers() {
        for (SlotObserver observer : observers) {
            observer.update(centerName, workoutType, startTime, endTime);
        }
        observers.clear();
    }

    @Override
    public String toString() {
        return centerName + " | " + workoutType + " | " + startTime + "-" + endTime + " | Seats: " + availableSeats + "/" + totalSeats;
    }

}