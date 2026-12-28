
package com.developerjourney.ui;

import java.util.Scanner;

/**
 * Displays and handles the main navigation menu for Developer Journey.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class MainMenu {

    private final Scanner scanner;

    /**
     * Creates the main menu.
     *
     * @param scanner scanner used to read user input
     */
    public MainMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Displays the main menu and reads a valid user selection.
     *
     * @return the selected menu option
     */
    public int display() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          DEVELOPER JOURNEY");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Available Learning Categories:");
        System.out.println();
        System.out.println("1. Java Fundamentals");
        System.out.println("2. Object-Oriented Programming");
        System.out.println("3. Git and Version Control");
        System.out.println("4. SQL and Databases");
        System.out.println();
        System.out.println("5. Learning Center");
        System.out.println("6. Java SE 25 Certification Practice");
        System.out.println("7. Interview Questions");
        System.out.println();
        System.out.println("0. Exit");
        System.out.println();

        while (true) {

            System.out.print("Select an option: ");

            String input = scanner.nextLine();

            try {

                int selection = Integer.parseInt(input);

                if (selection >= 0 && selection <= 7) {
                    return selection;
                }

                System.out.println(
                        "Invalid selection. Please enter 0 through 7.");

            } catch (NumberFormatException exception) {

                System.out.println(
                        "Invalid input. Please enter a number.");
            }
        }
    }
}
