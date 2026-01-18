package com.cleartrip.clearfit.model;

public class User implements SlotObserver {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void update(String centerName, String workoutType, int startTime, int endTime) {
        System.out.println("Notification for " + name + ": Slot available at "
                + centerName + " for " + workoutType + " (" + startTime + "-" + endTime + ")");
    }
}