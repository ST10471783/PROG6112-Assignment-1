/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainapp;

import java.util.Scanner;

/**
 *
 * @author dylan
 */
public class MainApp {
    public static void main(String[] args) {
        WorkoutManager manager = new WorkoutManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- FITTRACK MENU ---");
            System.out.println("1. Add Workout");
            System.out.println("2. View All Workouts");
            System.out.println("3. Search Workout by ID");
            System.out.println("4. Sort Workouts by Duration");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> manager.addWorkout();
                case 2 -> manager.viewAllWorkouts();
                case 3 -> manager.searchWorkoutById();
                case 4 -> manager.sortWorkoutsByDuration();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
}

/*
Bibliography:

Farrell, J., 2022. Java Programming. 10th ed. Boston, MA: Cengage Learning US.

 */
