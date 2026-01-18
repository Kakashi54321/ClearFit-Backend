package com.cleartrip.clearfit;

import com.cleartrip.clearfit.model.User;
import com.cleartrip.clearfit.model.WorkoutSlot;
import com.cleartrip.clearfit.service.CenterService;
import com.cleartrip.clearfit.service.UserService;
import com.cleartrip.clearfit.service.WorkoutService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("Starting ClearFit DEMO App");
        System.out.println();
        CenterService centerService = new CenterService();
        WorkoutService workoutService = new WorkoutService(centerService);
        UserService userService = new UserService();


        // Onboard centers
        centerService.addCenter("Koramangala");
        centerService.addCenterTimings("Koramangala", List.of(new int[]{6,9}, new int[]{18,21}));
        centerService.addCenterActivities("Koramangala", List.of("Weights","Cardio","Yoga","Swimming"));

        centerService.addCenter("Bellandur");
        centerService.addCenterTimings("Bellandur", List.of(new int[]{7,10}, new int[]{19,22}));
        centerService.addCenterActivities("Bellandur", List.of("Weights","Cardio","Yoga"));

        // Admin adds workouts
        workoutService.addWorkout("Koramangala","Weights",6,7,100);
        //workoutService.addWorkout("Koramangala","Weights",6,7,100);
        workoutService.addWorkout("Koramangala","Cardio",7,8,150);
        workoutService.addWorkout("Koramangala","Yoga",8,9,200);
        // workoutService.addWorkout("Bellandur","Weights",18,19,100);
        //workoutService.addWorkout("Bellandur","Swimming",19,20,100);
        workoutService.addWorkout("Bellandur","Cardio",19,20,20);
        workoutService.addWorkout("Bellandur","Weights",20,21,100);
        workoutService.addWorkout("Bellandur","Weights",21,22,100);

        // Register user
        userService.register("Vaibhav");
        System.out.println();

        // View workout availability
        System.out.println("=== View Workouts by Type (Weights) ===");
        workoutService.viewByWorkout("Weights").forEach(System.out::println);
        System.out.println();

        // Book a session
        WorkoutSlot slot = workoutService.findSlot("Koramangala","Weights",6,7);
        boolean booked = slot.book("Vaibhav");
        //boolean booked1 = slot.book("Vaibhav");
        System.out.println("After booking: " + slot);
        System.out.println();

        // View workout availability
        System.out.println("=== View Workouts by Type (Weights) ===");
        workoutService.viewByWorkout("Weights").forEach(System.out::println);
        System.out.println();

        // Cancel a session
        boolean cancelled = slot.cancel("Vaibhav");
        System.out.println("After cancellation: " + slot);
        System.out.println();

        // View workout availability
        System.out.println("=== View Workouts by Type (Weights) and CenterName (Koramangala) ===");
        workoutService.viewByWorkoutAndCenter("Weights", "Koramangala").forEach(System.out::println);
        System.out.println();

        // Notify feature demo
        User vaibhav = userService.getUser("Vaibhav");
        slot.addObserver(vaibhav, vaibhav.getName());
        slot.book("OtherUser");
        slot.cancel("OtherUser");



        /*
        // Concurrency EXAMPLE

        // Onboard centers
        centerService.addCenter("Koramangala");
        centerService.addCenterTimings("Koramangala", List.of(new int[]{6,9}, new int[]{18,21}));
        centerService.addCenterActivities("Koramangala", List.of("Weights","Cardio","Yoga","Swimming"));

        // Admin adds workouts
        workoutService.addWorkout("Koramangala","Weights",6,7,5); // small seat count for demo

        // Register users
        userService.register("Vaibhav");
        userService.register("Nilesh");
        userService.register("Arjun");
        userService.register("Ravi");
        userService.register("Sneha");

        // === Normal booking demo ===
        WorkoutSlot slot = workoutService.findSlot("Koramangala","Weights",6,7);
        slot.book("Vaibhav");
        slot.cancel("Vaibhav");

        // === Concurrency demo ===
        System.out.println("\n=== Concurrency Demo: Multiple users booking simultaneously ===");

        Runnable bookingTask = () -> {
            String threadName = Thread.currentThread().getName();
            boolean booked = slot.book(threadName);
            System.out.println("Thread " + threadName + " booking result: " + booked);
        };

        // Create 6 threads (more than available seats)
        Thread t1 = new Thread(bookingTask, "Nilesh");
        Thread t2 = new Thread(bookingTask, "Arjun");
        Thread t3 = new Thread(bookingTask, "Ravi");
        Thread t4 = new Thread(bookingTask, "Sneha");
        Thread t5 = new Thread(bookingTask, "Kiran");
        Thread t6 = new Thread(bookingTask, "Megha");

        // Start threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();

        // Wait for all threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
            t6.join();
        } catch (InterruptedException e) {
            System.out.println("[Exception] in Concurrency : " + e.toString());
            e.printStackTrace();
        }

        System.out.println("Final seat availability: " + slot.getAvailableSeats());

        */

        System.out.println("ClearFit App DEMO COMPLETED");
    }
}