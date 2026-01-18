package com.cleartrip.clearfit.model;

public interface SlotObserver {
    void update(String centerName, String workoutType, int startTime, int endTime);
}