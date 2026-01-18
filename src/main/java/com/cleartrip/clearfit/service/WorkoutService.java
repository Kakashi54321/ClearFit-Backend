package com.cleartrip.clearfit.service;

import com.cleartrip.clearfit.model.*;
import com.cleartrip.clearfit.exception.*;

import java.util.*;

public class WorkoutService {
    private final List<WorkoutSlot> slots = new ArrayList<>();
    private final CenterService centerService;

    public WorkoutService(CenterService centerService) {
        this.centerService = centerService;
    }

    public boolean addWorkout(String centerName, String workoutType, int start, int end, int seats) {
        boolean exists = slots.stream().anyMatch(s -> s.getCenterName().equals(centerName) &&
                                                    s.getWorkoutType().equals(workoutType) &&
                                                    s.getStartTime() == start &&
                                                    s.getEndTime() == end
                                                );
        if (exists) {
            throw new BookingException("Duplicate workout slot not allowed.");
        }

        Center c = centerService.getCenter(centerName);
        if (c == null) throw new CenterNotFoundException("Center '" + centerName + "' not found.");

        boolean validTime = c.getTimings().stream().anyMatch(t -> start >= t[0] && end <= t[1]);
        boolean validActivity = c.getActivities().contains(workoutType);

        if (!validTime) throw new InvalidWorkoutException("Invalid timing for workout at center " + centerName);
        if (!validActivity) throw new InvalidWorkoutException("Workout type '" + workoutType + "' not allowed at center " + centerName);

        slots.add(new WorkoutSlot(centerName, workoutType, start, end, seats));
        System.out.println("[WORKOUT ADDED] Center: " + centerName +
                " | Activity: " + workoutType +
                " | Timing: " + start + "-" + end +
                " | Seats: " + seats);
        return true;
    }

    public List<WorkoutSlot> viewByWorkout(String workoutType) {
        return slots.stream()
                .filter(s -> s.getWorkoutType().equals(workoutType))
                .sorted(Comparator.comparingInt(WorkoutSlot::getStartTime))
                .toList();
    }

    public List<WorkoutSlot> viewByWorkoutAndCenter(String workoutType, String centerName) {
        return slots.stream()
                .filter(s -> s.getWorkoutType().equals(workoutType) && s.getCenterName().equals(centerName))
                .sorted(Comparator.comparingInt(WorkoutSlot::getAvailableSeats))
                .toList();
    }

    public WorkoutSlot findSlot(String centerName, String workoutType, int start, int end) {
        return slots.stream()
                .filter(s -> s.getCenterName().equals(centerName) && s.getWorkoutType().equals(workoutType)
                        && s.getStartTime() == start && s.getStartTime() < end)
                .findFirst()
                .orElseThrow(() -> new BookingException("Workout slot not found for " + workoutType + " at " + centerName));
    }
}