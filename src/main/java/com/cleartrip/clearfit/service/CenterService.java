package com.cleartrip.clearfit.service;

import com.cleartrip.clearfit.model.Center;
import java.util.*;

public class CenterService {
    private final Map<String, Center> centers = new HashMap<>();

    public void addCenter(String name) {
        centers.put(name, new Center(name));
        System.out.println("[CENTER ADDED] New center onboarded: " + name);
    }

    public void addCenterTimings(String name, List<int[]> timings) {
        Center c = centers.get(name);
        if (c != null) {
            for (int[] t : timings) {
                c.addTiming(t[0], t[1]);
                System.out.println("[TIMING ADDED] Center: " + name + " | Timing: " + t[0] + "-" + t[1]);
            }
        }else{
            System.out.println("[TIMING FAILED] Center not found: " + name);
        }
    }

    public void addCenterActivities(String name, List<String> activities) {
        Center c = centers.get(name);
        if (c != null) {
            for (String a : activities) {
                c.addActivity(a);
                System.out.println("[ACTIVITY ADDED] Center: " + name + " | Activity: " + a);
            }
        } else {
            System.out.println("[ACTIVITY FAILED] Center not found: " + name);
        }

    }

    public Center getCenter(String name) {
        System.out.println("[CENTER FETCH] Fetching center: " + name);
        return centers.get(name);
    }
}