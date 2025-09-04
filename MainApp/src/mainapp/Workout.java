/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainapp;

/**
 *
 * @author dylan
 */
public class Workout {
    private String workoutId;
    private String workoutType;
    private int durationMinutes;

    public Workout(String workoutId, String workoutType, int durationMinutes) {
        this.workoutId = workoutId;
        this.workoutType = workoutType;
        this.durationMinutes = durationMinutes;
    }

    public String getWorkoutId() {
        return workoutId;
    }

    public String getWorkoutType() {
        return workoutType;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getDetails() {
        return "Workout ID: " + workoutId +
               "\nType: " + workoutType +
               "\nDuration: " + durationMinutes + " minutes";
    }
}