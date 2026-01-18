package com.cleartrip.clearfit.model;

import java.util.*;

public class Center {
    private final String name;
    private final List<String> activities;
    private final List<int[]> timings; // each timing as [start,end]

    public Center(String name) {
        this.name = name;
        this.activities = new ArrayList<>();
        this.timings = new ArrayList<>();
    }

    public String getName() { return name; }
    public List<String> getActivities() { return activities; }
    public List<int[]> getTimings() { return timings; }

    public void addActivity(String activity) { activities.add(activity); }
    public void addTiming(int start, int end) { timings.add(new int[]{start,end}); }
}