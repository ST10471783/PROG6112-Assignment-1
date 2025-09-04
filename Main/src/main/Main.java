/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import java.util.Scanner;

/**
 *
 * @author dylan
 */
public class Main {
    public static void main(String[] args) {
        Series seriesApp = new Series();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("LATEST SERIES - 2025");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String launch = scanner.nextLine();
            if (!launch.equals("1")) break;

            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");

            

             try {
                choice = Integer.parseInt(scanner.nextLine());

                if (choice == 1) {
                    seriesApp.CaptureSeries();
                } else if (choice == 2) {
                    seriesApp.SearchSeries();
                } else if (choice == 3) {
                    seriesApp.UpdateSeries();
                } else if (choice == 4) {
                    seriesApp.DeleteSeries();
                } else if (choice == 5) {
                    seriesApp.SeriesReport();
                } else if (choice == 6) {
                    seriesApp.ExitSeriesApplication();
                } else {
                    System.out.println("Invalid option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }

        } while (true);
    }
}

/*
Bibliography:

Farrell, J., 2022. Java Programming. 10th ed. Boston, MA: Cengage Learning US.

 */
