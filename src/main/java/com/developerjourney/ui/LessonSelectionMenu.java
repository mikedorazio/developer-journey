
package com.developerjourney.ui;

import java.util.List;
import java.util.Scanner;

import com.developerjourney.model.Lesson;

/**
 * Displays available lessons in one or two columns and handles lesson
 * selection.
 *
 * @author Developer Journey
 * @version 1.1
 */
public class LessonSelectionMenu {

    private static final int COLUMN_GAP = 4;
    private static final int DEFAULT_TERMINAL_WIDTH = 150;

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
        System.out.println("==============================================");
        System.out.printf("             AVAILABLE LESSONS (%d)%n", lessons.size());
        System.out.println("==============================================");

        int terminalWidth = getTerminalWidth();

        if (terminalWidth >= 100 && lessons.size() > 1) {
            displayTwoColumns(lessons, terminalWidth);
        } else {
            displayOneColumn(lessons);
        }

        System.out.println();
        System.out.println("0. Return to Previous Menu");
        System.out.println("----------------------------------------------");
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

    /**
     * Displays lessons in two fixed-width columns.
     *
     * @param lessons       available lessons
     * @param terminalWidth available terminal width
     */
    private void displayTwoColumns(List<Lesson> lessons, int terminalWidth) {

        int leftCount = (lessons.size() + 1) / 2;
        int columnWidth = (terminalWidth - COLUMN_GAP) / 2;

        for (int i = 0; i < leftCount; i++) {

            int rightIndex = i + leftCount;

            String left = formatLesson(lessons, i, columnWidth);

            if (rightIndex < lessons.size()) {

                String right = formatLesson(lessons, rightIndex, columnWidth);

                System.out.printf(
                        "%-" + (columnWidth + COLUMN_GAP) + "s%s%n",
                        left,
                        right);

            } else {
                System.out.println(left);
            }
        }
    }

    /**
     * Displays lessons in a single column.
     *
     * @param lessons available lessons
     */
    private void displayOneColumn(List<Lesson> lessons) {

        for (int i = 0; i < lessons.size(); i++) {
            System.out.println(
                    formatLesson(lessons, i, getTerminalWidth()));
        }
    }

    /**
     * Formats a lesson to fit within the specified column width.
     *
     * @param lessons     available lessons
     * @param index       zero-based lesson index
     * @param columnWidth maximum display width
     * @return formatted lesson description
     */
    private String formatLesson(
            List<Lesson> lessons,
            int index,
            int columnWidth) {

        Lesson lesson = lessons.get(index);

        String difficulty = lesson.getDifficulty();

        if (difficulty.length() > 3) {
            difficulty = difficulty.substring(0, 3);
        }

        String prefix = String.format(
                "%2d. ",
                index + 1);

        String suffix = String.format(
                " [%s, %dm]",
                difficulty,
                lesson.getEstimatedMinutes());

        int availableTitleWidth = columnWidth - prefix.length() - suffix.length();

        String title = lesson.getTitle();

        if (title.length() > availableTitleWidth) {
            title = title.substring(0, Math.max(0, availableTitleWidth - 3)) + "...";
        }

        return prefix + title + suffix;
    }

    /**
     * Gets the terminal width from the COLUMNS environment variable.
     *
     * @return terminal width, or the default width when unavailable
     */
    private int getTerminalWidth() {

        String columns = System.getenv("COLUMNS");

        if (columns != null) {
            try {
                return Integer.parseInt(columns);
            } catch (NumberFormatException ignored) {
                // Use the default width.
            }
        }

        return DEFAULT_TERMINAL_WIDTH;
    }
}
