/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainapp;

/**
 *
 * @author dylan
 */
import java.util.Scanner;

public class WorkoutManager {
    private Workout[] workouts = new Workout[10];
    private int count = 0;
    private Scanner scanner = new Scanner(System.in);

    public void addWorkout() {
        if (count >= workouts.length) {
            System.out.println("Workout log is full!");
            return;
        }

        System.out.print("Enter Workout ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Workout Type (e.g., Cardio, Strength): ");
        String type = scanner.nextLine();

        System.out.print("Enter Duration (minutes): ");
        int duration = Integer.parseInt(scanner.nextLine());

        if (type.equalsIgnoreCase("Strength")) {
            System.out.print("Enter Weight Lifted (kg): ");
            int weight = Integer.parseInt(scanner.nextLine());
            workouts[count++] = new StrengthWorkout(id, type, duration, weight);
        } else {
            workouts[count++] = new Workout(id, type, duration);
        }

        System.out.println("Workout added successfully!");
    }

    public void viewAllWorkouts() {
        if (count == 0) {
            System.out.println("No workouts logged.");
            return;
        }

        System.out.println("\n--- WORKOUT REPORT ---");
        for (int i = 0; i < count; i++) {
            System.out.println("Workout " + (i + 1));
            System.out.println(workouts[i].getDetails());
            System.out.println();
        }
    }

    public void searchWorkoutById() {
        System.out.print("Enter Workout ID to search: ");
        String id = scanner.nextLine();

        for (int i = 0; i < count; i++) {
            if (workouts[i].getWorkoutId().equalsIgnoreCase(id)) {
                System.out.println("Workout found:");
                System.out.println(workouts[i].getDetails());
                return;
            }
        }

        System.out.println("Workout not found.");
    }

    public void sortWorkoutsByDuration() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (workouts[i].getDurationMinutes() > workouts[j].getDurationMinutes()) {
                    Workout temp = workouts[i];
                    workouts[i] = workouts[j];
                    workouts[j] = temp;
                }
            }
        }
        System.out.println("Workouts sorted by duration.");
    }
}