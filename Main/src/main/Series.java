/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author dylan
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            try {
                int ageInt = Integer.parseInt(age);
                if (ageInt >= 2 && ageInt <= 18) break;
                else System.out.println("Invalid age! Please enter a number between 2 and 18.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }

        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!");
    }

    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.print("Enter the new series name: ");
                s.SeriesName = scanner.nextLine();

                String age;
                while (true) {
                    System.out.print("Enter the new age restriction: ");
                    age = scanner.nextLine();
                    try {
                        int ageInt = Integer.parseInt(age);
                        if (ageInt >= 2 && ageInt <= 18) break;
                        else System.out.println("Invalid age! Please enter a number between 2 and 18.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter a number.");
                    }
                }
                s.SeriesAge = age;

                System.out.print("Enter the new number of episodes: ");
                s.SeriesNumberOfEpisodes = scanner.nextLine();
                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + "? Yes (y) to delete: ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                }
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series to display.");
            return;
        }
        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + count++);
            System.out.println(s);
            System.out.println();
        }
    }

    public void ExitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }
}