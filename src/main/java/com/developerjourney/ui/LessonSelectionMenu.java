
package com.developerjourney.ui;

import java.util.List;
import java.util.Scanner;

import com.developerjourney.model.Lesson;

/**
 * Displays available lessons and handles lesson selection.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LessonSelectionMenu {

    private final Scanner scanner;

    /**
     * Creates the lesson selection menu.
     *
     * @param scanner shared console input scanner
     */
    public LessonSelectionMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Displays available lessons and returns the user's selection.
     *
     * @param lessons lessons available in the selected category
     * @return selected lesson number, 0 to return, or -1 for invalid input
     */
    public int display(List<Lesson> lessons) {

        System.out.println();
        System.out.println("======================================");
        System.out.println("             AVAILABLE LESSONS");
        System.out.println("======================================");

        for (int i = 0; i < lessons.size(); i++) {

            Lesson lesson = lessons.get(i);

            System.out.printf(
                    "%d. %s [%s - %d minutes]%n",
                    i + 1,
                    lesson.getTitle(),
                    lesson.getDifficulty(),
                    lesson.getEstimatedMinutes());
        }

        System.out.println("0. Return to Previous Menu");
        System.out.println("--------------------------------------");
        System.out.print("Select a lesson: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
            System.out.print("Select a lesson: ");
        }

        int selection = scanner.nextInt();
        scanner.nextLine();

        if (selection < 0 || selection > lessons.size()) {
            System.out.println("Invalid selection. Please try again.");
            return -1;
        }

        return selection;
    }
}
