/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */

public class Main {
    private static final ArrayList<Series> seriesList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");

        String input = scanner.nextLine();
        if (!input.equals("1")) {
            System.out.println("Application exited.");
            return;
        }

        displayMenu();
    }

    private static void displayMenu() {
        while (true) {
            System.out.println("\nMENU:");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report");
            System.out.println("(6) Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": captureSeries(); break;
                case "2": searchSeries(); break;
                case "3": updateSeries(); break;
                case "4": deleteSeries(); break;
                case "5": printReport(); break;
                case "6":
                    System.out.print("Are you sure you want to exit? (Yes/No): ");
                    if (scanner.nextLine().equalsIgnoreCase("Yes")) {
                        System.out.println("Exiting...");
                        return;
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void captureSeries() {
        System.out.println("\n--- Capture New Series ---");

        System.out.print("Enter series ID: ");
        String id = scanner.nextLine();

        if (seriesExists(id)) {
            System.out.println("Series with this ID already exists!");
            return;
        }

        System.out.print("Enter series name: ");
        String name = scanner.nextLine();

        int age = getValidNumber("Enter age restriction (2–18): ", 2, 18);
        int episodes = getValidNumber("Enter number of episodes: ", 1, Integer.MAX_VALUE);

        seriesList.add(new Series(id, name, age, episodes));
        System.out.println("Series added successfully!");
    }

    private static boolean seriesExists(String id) {
        return seriesList.stream().anyMatch(s -> s.getId().equals(id));
    }

    private static int getValidNumber(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int num = Integer.parseInt(scanner.nextLine());
                if (num >= min && num <= max) {
                    return num;
                }
                System.out.println("Value must be between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number.");
            }
        }
    }

    private static void searchSeries() {
        System.out.println("\n--- Search Series ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series to search.");
            return;
        }

        System.out.print("Enter series ID to search: ");
        String id = scanner.nextLine();

        seriesList.stream()
            .filter(s -> s.getId().equals(id))
            .findFirst()
            .ifPresentOrElse(
                s -> System.out.println("\nSeries found:\n" + s),
                () -> System.out.println("Series not found.")
            );
    }

    private static void updateSeries() {
        System.out.println("\n--- Update Series ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series to update.");
            return;
        }

        System.out.print("Enter series ID to update: ");
        String id = scanner.nextLine();

        for (int i = 0; i < seriesList.size(); i++) {
            Series current = seriesList.get(i);
            if (current.getId().equals(id)) {
                System.out.println("\nCurrent details:\n" + current);

                System.out.print("New name (blank to keep current): ");
                String name = scanner.nextLine();
                if (name.isBlank()) name = current.getName();

                System.out.print("New age restriction (blank to keep current): ");
                String ageInput = scanner.nextLine();
                int age = ageInput.isBlank() ? current.getAgeRestriction() : parseOrDefault(ageInput, current.getAgeRestriction(), 2, 18);

                System.out.print("New number of episodes (blank to keep current): ");
                String epInput = scanner.nextLine();
                int episodes = epInput.isBlank() ? current.getNumberOfEpisodes() : parseOrDefault(epInput, current.getNumberOfEpisodes(), 1, Integer.MAX_VALUE);

                // Replace old object with new one
                seriesList.set(i, new Series(id, name, age, episodes));
                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series not found.");
    }

    private static int parseOrDefault(String input, int defaultValue, int min, int max) {
        try {
            int value = Integer.parseInt(input);
            if (value >= min && value <= max) return value;
        } catch (NumberFormatException ignored) {}
        return defaultValue;
    }

    private static void deleteSeries() {
        System.out.println("\n--- Delete Series ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series to delete.");
            return;
        }

        System.out.print("Enter series ID to delete: ");
        String id = scanner.nextLine();

        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).getId().equals(id)) {
                System.out.println("\nSeries to delete:\n" + seriesList.get(i));
                System.out.print("Are you sure? (Yes/No): ");
                if (scanner.nextLine().equalsIgnoreCase("Yes")) {
                    seriesList.remove(i);
                    System.out.println("Series deleted.");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("Series not found.");
    }

    private static void printReport() {
        System.out.println("\n--- Series Report ---");

        if (seriesList.isEmpty()) {
            System.out.println("No series captured yet.");
            return;
        }

        System.out.println("Total series: " + seriesList.size());
        Series top = null;

        for (Series s : seriesList) {
            System.out.println(s + "\n----------------------");
            if (top == null || s.getNumberOfEpisodes() > top.getNumberOfEpisodes()) {
                top = s;
            }
        }

        System.out.println("\nSeries with most episodes (" + top.getNumberOfEpisodes() + "): " + top.getName());
    }
}
