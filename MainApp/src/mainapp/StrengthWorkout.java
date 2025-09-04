/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainapp;

/**
 *
 * @author dylan
 */
public class StrengthWorkout extends Workout {
    private int weightLiftedKg;

    public StrengthWorkout(String workoutId, String workoutType, int durationMinutes, int weightLiftedKg) {
        super(workoutId, workoutType, durationMinutes);
        this.weightLiftedKg = weightLiftedKg;
    }

    public int getWeightLiftedKg() {
        return weightLiftedKg;
    }

    @Override
    public String getDetails() {
        return super.getDetails() +
               "\nWeight Lifted: " + weightLiftedKg + " kg";
    }
}