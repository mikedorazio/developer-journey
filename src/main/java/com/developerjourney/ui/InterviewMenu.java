
package com.developerjourney.ui;

import java.util.List;
import java.util.Scanner;

/**
 * Displays menus and handles user selections for interview preparation.
 *
 * @author Developer Journey
 */
public class InterviewMenu {

    private final Scanner scanner;

    /**
     * Constructs the interview menu using the supplied Scanner.
     *
     * @param scanner the Scanner used to read user input
     */
    public InterviewMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Displays the available interview question categories.
     *
     * @param categories the available categories
     * @return the user's selection
     */
    public int displayCategories(List<String> categories) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          INTERVIEW QUESTIONS");
        System.out.println("========================================");

        for (int i = 0; i < categories.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, categories.get(i));
        }

        System.out.println("0. Return to Main Menu");
        System.out.println("----------------------------------------");

        return readSelection(categories.size());
    }

    /**
     * Displays the available topics within a category.
     *
     * @param category the selected category
     * @param topics   the available topics
     * @return the user's selection
     */
    public int displayTopics(String category, List<String> topics) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("CATEGORY: " + category.toUpperCase());
        System.out.println("========================================");

        System.out.println("1. All Topics");

        for (int i = 0; i < topics.size(); i++) {
            System.out.printf("%d. %s%n", i + 2, topics.get(i));
        }

        System.out.println("0. Return to Previous Menu");
        System.out.println("----------------------------------------");

        return readSelection(topics.size() + 1);
    }

    /**
     * Displays the available difficulty levels for a selected topic.
     *
     * @param topic        the selected topic
     * @param difficulties the available difficulty levels
     * @return the user's selection
     */
    public int displayDifficulties(String topic, List<String> difficulties) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("TOPIC: " + topic.toUpperCase());
        System.out.println("========================================");

        System.out.println("1. All Difficulty Levels");

        for (int i = 0; i < difficulties.size(); i++) {
            System.out.printf("%d. %s%n",
                    i + 2,
                    capitalize(difficulties.get(i)));
        }

        System.out.println("0. Return to Previous Menu");
        System.out.println("----------------------------------------");

        return readSelection(difficulties.size() + 1);
    }

    /**
     * Reads and validates a numeric menu selection.
     *
     * @param maximumSelection the highest valid menu selection
     * @return the validated selection
     */
    public int readSelection(int maximumSelection) {

        while (true) {

            System.out.print("Enter selection: ");

            String input = scanner.nextLine().trim();

            try {
                int selection = Integer.parseInt(input);

                if (selection >= 0 && selection <= maximumSelection) {
                    return selection;
                }

                System.out.println(
                        "Please enter a number between 0 and "
                                + maximumSelection + ".");

            } catch (NumberFormatException exception) {
                System.out.println("Invalid selection. Please enter a number.");
            }
        }
    }

    /**
     * Displays the available difficulty levels for an interview category.
     *
     * @param category     the selected interview category
     * @param difficulties the available difficulty levels
     * @return the user's menu selection
     */
    public int displayCategoryDifficulties(
            String category,
            List<String> difficulties) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("  INTERVIEW QUESTIONS - DIFFICULTY");
        System.out.println("========================================");
        System.out.println("CATEGORY: " + category);
        System.out.println();
        System.out.println("1. All Difficulty Levels");

        for (int i = 0; i < difficulties.size(); i++) {
            System.out.printf("%d. %s%n", i + 2, capitalize(difficulties.get(i)));
        }

        System.out.println("0. Return to Categories");
        System.out.println();

        return readSelection(difficulties.size() + 1);
    }

    /**
     * Capitalizes the first character of a string.
     *
     * @param value the value to capitalize
     * @return the capitalized value
     */
    private String capitalize(String value) {

        if (value == null || value.isBlank()) {
            return value;
        }

        return value.substring(0, 1).toUpperCase()
                + value.substring(1).toLowerCase();
    }
}
