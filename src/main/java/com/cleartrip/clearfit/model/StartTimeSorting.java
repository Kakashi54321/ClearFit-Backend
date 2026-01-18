package com.cleartrip.clearfit.model;

import java.util.*;

public class StartTimeSorting implements ISort{
    List<WorkoutSlot> slots;
    String workoutType;

    public StartTimeSorting(List<WorkoutSlot> _slots, String workoutType){
        this.slots = _slots;
        this.workoutType = workoutType;
    }

    public List<WorkoutSlot> sort(List<WorkoutSlot> slots){
        return slots.stream()
                .filter(s -> s.getWorkoutType().equals(workoutType))
                .sorted(Comparator.comparingInt(WorkoutSlot::getStartTime))
                .toList();
    }
}
