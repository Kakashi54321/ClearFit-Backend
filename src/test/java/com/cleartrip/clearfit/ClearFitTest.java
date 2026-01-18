package com.cleartrip.clearfit;

import com.cleartrip.clearfit.model.User;
import com.cleartrip.clearfit.model.WorkoutSlot;
import com.cleartrip.clearfit.service.CenterService;
import com.cleartrip.clearfit.service.UserService;
import com.cleartrip.clearfit.service.WorkoutService;
import com.cleartrip.clearfit.exception.*;

import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ClearFitTest {

    private CenterService centerService;
    private WorkoutService workoutService;
    private UserService userService;

    @BeforeEach
    void setup() {
        centerService = new CenterService();
        workoutService = new WorkoutService(centerService);
        userService = new UserService();

        // Onboard centers
        centerService.addCenter("Koramangala");
        centerService.addCenterTimings("Koramangala", List.of(new int[]{6,9}, new int[]{18,21}));
        centerService.addCenterActivities("Koramangala", List.of("Weights","Cardio","Yoga","Swimming"));

        centerService.addCenter("Bellandur");
        centerService.addCenterTimings("Bellandur", List.of(new int[]{7,10}, new int[]{19,22}));
        centerService.addCenterActivities("Bellandur", List.of("Weights","Cardio","Yoga"));

        // Admin adds workouts
        workoutService.addWorkout("Koramangala","Weights",6,7,100);
        workoutService.addWorkout("Koramangala","Cardio",7,8,150);
        workoutService.addWorkout("Koramangala","Yoga",8,9,200);
        workoutService.addWorkout("Bellandur","Cardio",19,20,20);
        workoutService.addWorkout("Bellandur","Weights",20,21,100);
        workoutService.addWorkout("Bellandur","Weights",21,22,100);

        // Register user
        userService.register("Vaibhav");
    }

    @Test
    void testDuplicateUserException() {
        assertThrows(DuplicateUserException.class, () -> userService.register("Vaibhav"));
    }

    @Test
    void testCenterNotFoundException() {
        assertThrows(CenterNotFoundException.class, () ->
                workoutService.addWorkout("NonExistentCenter","Weights",6,7,50));
    }

    @Test
    void testInvalidWorkoutExceptionForTiming() {
        assertThrows(InvalidWorkoutException.class, () ->
                workoutService.addWorkout("Bellandur","Weights",18,19,50));
    }

    @Test
    void testInvalidWorkoutExceptionForActivity() {
        assertThrows(InvalidWorkoutException.class, () ->
                workoutService.addWorkout("Bellandur","Swimming",19,20,50));
    }

    @Test
    void testBookingExceptionForNonExistentSlot() {
        assertThrows(BookingException.class, () ->
                workoutService.findSlot("Koramangala","Yoga",10,11));
    }
}