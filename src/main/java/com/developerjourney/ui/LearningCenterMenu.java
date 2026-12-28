package com.developerjourney.ui;

import java.util.List;
import java.util.Scanner;

/**
 * Displays the Learning Center category menu and handles user selection.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LearningCenterMenu {

    private final Scanner scanner;

    /**
     * Creates the Learning Center menu.
     *
     * @param scanner shared console input scanner
     */
    public LearningCenterMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Displays available learning categories and returns the selection.
     *
     * @param categories available learning categories
     * @return selected category number, or 0 to return to the main menu
     */
    public int display(List<String> categories) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("           LEARNING CENTER");
        System.out.println("======================================");

        for (int i = 0; i < categories.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, categories.get(i));
        }

        System.out.println();
        System.out.println("0. Return to Main Menu");
        System.out.println("--------------------------------------");
        System.out.print("Select a category: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
            System.out.print("Select a category: ");
        }

        int selection = scanner.nextInt();
        scanner.nextLine();

        if (selection < 0 || selection > categories.size()) {
            System.out.println("Invalid selection. Please try again.");
            return -1;
        }

        return selection;
    }
}