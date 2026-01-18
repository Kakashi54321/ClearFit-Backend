package com.cleartrip.clearfit.service;


import com.cleartrip.clearfit.model.WorkoutSlot;

public class SwapService {

    public void swap(WorkoutSlot slotA, WorkoutSlot slotB, String userName){
        User user = users.get(userName);

        slotA.cancel(user);
        slotB.book(user);
    }
}
