
package com.developerjourney.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Displays and handles navigation within a learning category.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class CategoryMenu {

    private static final List<String> DIFFICULTY_ORDER = List.of("BEGINNER", "INTERMEDIATE", "ADVANCED");

    private final Scanner scanner;

    /**
     * Creates a category menu.
     *
     * @param scanner scanner used to read user input
     */
    public CategoryMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Displays the existing category menu.
     *
     * @param category            name of the learning category
     * @param topics              available topics within the category
     * @param hasIncorrectAnswers whether incorrect answers are available
     * @return selected menu option
     */
    public int display(
            String category,
            List<String> topics,
            boolean hasIncorrectAnswers) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          " + category.toUpperCase());
        System.out.println("========================================");
        System.out.println();

        System.out.println("1. Take entire quiz");
        System.out.println("2. Take entire quiz (randomized)");
        System.out.println("3. Review incorrect answers");

        for (int i = 0; i < topics.size(); i++) {
            System.out.println((i + 4) + ". " + topics.get(i));
        }

        System.out.println();
        System.out.println("0. Return to main menu");
        System.out.println();

        while (true) {

            System.out.print("Select an option: ");
            String input = scanner.nextLine();

            try {
                int selection = Integer.parseInt(input);

                if (selection == 3 && !hasIncorrectAnswers) {
                    System.out.println(
                            "There are no incorrect answers to review.");
                    continue;
                }

                if (selection >= 0 && selection <= topics.size() + 3) {
                    return selection;
                }

                System.out.println("Invalid selection. Please try again.");

            } catch (NumberFormatException exception) {
                System.out.println(
                        "Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Displays a category menu with dynamically available difficulty levels.
     *
     * @param category              name of the learning category
     * @param topics                available topics within the category
     * @param availableDifficulties difficulty levels represented in the question
     *                              bank
     * @param hasIncorrectAnswers   whether incorrect answers are available
     * @return selected menu option
     */
    public int display(
            String category,
            List<String> topics,
            List<String> availableDifficulties,
            boolean hasIncorrectAnswers) {

        {
            List<String> difficulties = getOrderedDifficulties(availableDifficulties);

            List<String> menuOptions = new ArrayList<>();

            menuOptions.add("1. Take entire quiz");
            menuOptions.add("2. Take entire quiz (randomized)");

            int option = 3;

            for (String difficulty : difficulties) {
                menuOptions.add(option + ". "
                        + capitalize(difficulty) + " quiz");
                option++;
            }

            int reviewOption = option;

            menuOptions.add(reviewOption + ". Review incorrect answers");

            int topicStartOption = reviewOption + 1;

            for (int i = 0; i < topics.size(); i++) {
                menuOptions.add(
                        (topicStartOption + i) + ". " + topics.get(i));
            }

            System.out.println();
            System.out.println("========================================");
            System.out.println("          " + category.toUpperCase());
            System.out.println("========================================");
            System.out.println();

            printMenuOptions(menuOptions);

            System.out.println();
            System.out.println("0. Return to main menu");
            System.out.println();

            while (true) {

                System.out.print("Select an option: ");
                String input = scanner.nextLine();

                try {
                    int selection = Integer.parseInt(input);

                    if (selection == reviewOption && !hasIncorrectAnswers) {
                        System.out.println(
                                "There are no incorrect answers to review.");
                        continue;
                    }

                    if (selection >= 0
                            && selection <= topicStartOption + topics.size() - 1) {
                        return selection;
                    }

                    System.out.println("Invalid selection. Please try again.");

                } catch (NumberFormatException exception) {
                    System.out.println(
                            "Invalid input. Please enter a number.");
                }
            }
        }

    }

    /**
     * Displays topics available within a selected difficulty level.
     *
     * @param category   name of the learning category
     * @param difficulty selected difficulty level
     * @param topics     topics containing questions at that difficulty
     * @return selected option, where 1 represents all topics and
     *         subsequent options represent individual topics
     */
    public int displayDifficultyMenu(
            String category,
            String difficulty,
            List<String> topics) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("  " + category.toUpperCase()
                + " - " + capitalize(difficulty));
        System.out.println("========================================");
        System.out.println();

        System.out.println("1. All " + capitalize(difficulty) + " questions");

        for (int i = 0; i < topics.size(); i++) {
            System.out.println((i + 2) + ". " + topics.get(i));
        }

        System.out.println();
        System.out.println("0. Return to previous menu");
        System.out.println();

        return readSelection(topics.size() + 1);
    }

    /**
     * Displays difficulty levels available within a selected topic.
     *
     * @param topic                 selected topic
     * @param availableDifficulties difficulty levels available for the topic
     * @return selected option, where 1 represents all difficulty levels
     *         and subsequent options represent individual difficulty levels
     */
    public int displayTopicMenu(
            String topic,
            List<String> availableDifficulties) {

        List<String> difficulties = getOrderedDifficulties(availableDifficulties);

        System.out.println();
        System.out.println("========================================");
        System.out.println("          " + topic.toUpperCase());
        System.out.println("========================================");
        System.out.println();

        System.out.println("1. All difficulty levels");

        for (int i = 0; i < difficulties.size(); i++) {
            System.out.println((i + 2) + ". "
                    + capitalize(difficulties.get(i)));
        }

        System.out.println();
        System.out.println("0. Return to previous menu");
        System.out.println();

        return readSelection(difficulties.size() + 1);
    }

    /**
     * Displays menu options in one or two columns depending on menu size.
     *
     * Options are numbered sequentially down the left column and then
     * down the right column.
     *
     * @param menuOptions menu options to display
     */
    private void printMenuOptions(List<String> menuOptions) {

        if (menuOptions.size() <= 10) {

            for (String menuOption : menuOptions) {
                System.out.println(menuOption);
            }

            return;
        }

        int rows = (menuOptions.size() + 1) / 2;

        for (int i = 0; i < rows; i++) {

            String leftColumn = menuOptions.get(i);

            String rightColumn = "";

            int rightIndex = i + rows;

            if (rightIndex < menuOptions.size()) {
                rightColumn = menuOptions.get(rightIndex);
            }

            System.out.printf("%-38s%s%n", leftColumn, rightColumn);
        }
    }

    /**
     * Reads and validates a numeric menu selection.
     *
     * @param maximumSelection highest permitted menu option
     * @return validated menu selection
     */
    private int readSelection(int maximumSelection) {

        while (true) {

            System.out.print("Select an option: ");
            String input = scanner.nextLine();

            try {
                int selection = Integer.parseInt(input);

                if (selection >= 0 && selection <= maximumSelection) {
                    return selection;
                }

                System.out.println("Invalid selection. Please try again.");

            } catch (NumberFormatException exception) {
                System.out.println(
                        "Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Returns the available difficulty levels in their standard order.
     *
     * @param availableDifficulties difficulty levels found in the question bank
     * @return supported difficulty levels in beginner-to-advanced order
     */
    private List<String> getOrderedDifficulties(
            List<String> availableDifficulties) {

        List<String> orderedDifficulties = new ArrayList<>();

        for (String difficulty : DIFFICULTY_ORDER) {

            for (String available : availableDifficulties) {

                if (difficulty.equalsIgnoreCase(available)) {
                    orderedDifficulties.add(difficulty);
                    break;
                }
            }
        }

        return orderedDifficulties;
    }

    /**
     * Converts a difficulty name to a display-friendly format.
     *
     * @param difficulty difficulty name
     * @return formatted difficulty name
     */
    private String capitalize(String difficulty) {

        String lowerCase = difficulty.toLowerCase();

        return lowerCase.substring(0, 1).toUpperCase()
                + lowerCase.substring(1);
    }
}
