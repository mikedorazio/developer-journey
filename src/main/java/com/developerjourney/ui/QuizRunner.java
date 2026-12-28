
package com.developerjourney.ui;

import java.util.List;
import java.util.Scanner;

import com.developerjourney.model.Question;
import com.developerjourney.service.QuizService;

/**
 * Manages the interactive quiz experience.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class QuizRunner {

    private final Scanner scanner;
    private final QuizService quizService;

    /**
     * Creates a quiz runner.
     *
     * @param scanner     scanner used to read user input
     * @param quizService service used to evaluate answers
     */
    public QuizRunner(Scanner scanner, QuizService quizService) {
        this.scanner = scanner;
        this.quizService = quizService;
    }

    /**
     * Runs a quiz using the supplied questions.
     *
     * @param questions questions to present to the user
     */
    public List<Question> run(List<Question> questions, String quizTitle) {

        if (questions == null || questions.isEmpty()) {
            System.out.println("There are no questions available.");
            return null;
        }

        int score = 0;
        int questionNumber = 0;

        List<Question> incorrectQuestions = new java.util.ArrayList<>();

        System.out.println();
        System.out.println("========================================");
        System.out.println("          " + quizTitle.toUpperCase() + " QUIZ");
        System.out.println("========================================");

        for (Question question : questions) {

            questionNumber++;

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println("Question " + questionNumber
                    + " of " + questions.size());
            System.out.println("Question ID: " + question.getId());
            System.out.println("Topic: " + question.getTopic());
            System.out.println("Difficulty: " + question.getDifficulty());
            System.out.println("----------------------------------------");
            System.out.println();
            System.out.println(question.getQuestion());
            System.out.println();

            List<String> options = question.getOptions();

            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }
            System.out.println();
            System.out.println("0. Return to Main Menu");

            int selectedAnswer = getAnswer(options.size());

            if (selectedAnswer == -1) {
                System.out.println();
                System.out.println("Returning to Main Menu...");
                return null;
            }

            if (quizService.isCorrect(question, selectedAnswer)) {

                System.out.println();
                System.out.println("CORRECT!");
                score++;

            } else {

                System.out.println();
                System.out.println("INCORRECT!");
                System.out.println("Correct answer: "
                        + options.get(question.getCorrectAnswer()));

                incorrectQuestions.add(question);
            }

            System.out.println();
            System.out.println("Explanation:");
            System.out.println(question.getExplanation());

            System.out.println();
            System.out.print("Press Enter to continue...");

            scanner.nextLine();
        }

        displayResults(score, questions.size());

        return incorrectQuestions;
    }

    /**
     * Prompts the user until a valid answer is entered.
     *
     * @param numberOfOptions number of available answer choices
     * @return zero-based index of the selected answer
     */
    private int getAnswer(int numberOfOptions) {

        while (true) {

            System.out.print("Select your answer (1-"
                    + numberOfOptions + "): ");

            String input = scanner.nextLine();

            try {

                int selection = Integer.parseInt(input);

                if (selection == 0) {
                    return -1;
                }

                if (selection >= 1 && selection <= numberOfOptions) {
                    return selection - 1;
                }

                System.out.println("Please enter a number between 0 and "
                        + numberOfOptions + ".");

            } catch (NumberFormatException exception) {

                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Displays the final quiz results.
     *
     * @param score          number of correctly answered questions
     * @param totalQuestions total number of questions
     */
    private void displayResults(int score, int totalQuestions) {

        double percentage = (double) score / totalQuestions * 100;

        System.out.println();
        System.out.println("========================================");
        System.out.println("              QUIZ RESULTS");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Questions answered: " + totalQuestions);
        System.out.println("Correct answers:    " + score);
        System.out.println("Incorrect answers:  " + (totalQuestions - score));

        System.out.printf("Final score:        %.1f%%%n", percentage);

        System.out.println();
        System.out.println("========================================");
        System.out.println("Thank you for completing the quiz!");
        System.out.println("========================================");
    }
}
