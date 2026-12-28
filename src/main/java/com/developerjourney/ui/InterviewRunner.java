
package com.developerjourney.ui;

import java.util.List;
import java.util.Scanner;

import com.developerjourney.model.InterviewQuestion;

/**
 * Runs interview preparation sessions and displays individual interview
 * questions, hints, suggested approaches, and sample solutions.
 *
 * @author Developer Journey
 */
public class InterviewRunner {

    private final Scanner scanner;

    /**
     * Constructs the interview runner using the supplied Scanner.
     *
     * @param scanner the Scanner used to read user input
     */
    public InterviewRunner(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Runs an interview preparation session using the supplied questions.
     *
     * @param questions the interview questions to present
     */
    public void run(List<InterviewQuestion> questions) {

        if (questions == null || questions.isEmpty()) {
            System.out.println("\nNo interview questions are available.");
            return;
        }

        int currentQuestion = 0;

        while (currentQuestion < questions.size()) {

            InterviewQuestion question = questions.get(currentQuestion);

            displayQuestion(question, currentQuestion + 1, questions.size());

            displayPracticeInstructions(question);

            encourageIndependentPractice(question);

            int selection = displayQuestionMenu(question);

            switch (selection) {

                case 1:
                    displayHints(question);
                    break;

                case 2:
                    displayExpectedApproach(question);
                    break;

                case 3:
                    displaySampleSolution(question);
                    break;

                case 4:
                    displayEvaluationCriteria(question);
                    break;

                case 5:
                    displayFollowUpQuestions(question);
                    break;

                case 6:
                    currentQuestion++;
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid selection.");
            }
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("     INTERVIEW SESSION COMPLETED");
        System.out.println("========================================");
        System.out.println("You have completed all "
                + questions.size() + " questions.");
        System.out.println("Keep practicing!");
    }

    /**
     * Displays the main interview question and its supporting context.
     *
     * @param question       the interview question
     * @param questionNumber the current question number
     * @param totalQuestions the total number of questions
     */
    private void displayQuestion(
            InterviewQuestion question,
            int questionNumber,
            int totalQuestions) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("         INTERVIEW PRACTICE");
        System.out.println("========================================");

        System.out.printf("Question %d of %d%n",
                questionNumber, totalQuestions);

        System.out.println("ID: " + question.getId());
        System.out.println("Title: " + question.getTitle());
        System.out.println("Category: " + question.getCategory());
        System.out.println("Topic: " + question.getTopic());
        System.out.println("Difficulty: " + question.getDifficulty());
        System.out.println("Type: " + question.getQuestionType());
        System.out.println("Estimated Time: "
                + question.getEstimatedMinutes() + " minutes");

        System.out.println("----------------------------------------");
        System.out.println("QUESTION");
        System.out.println("----------------------------------------");
        System.out.println(question.getQuestion());

        if (question.getContext() != null
                && !question.getContext().isBlank()) {

            System.out.println();
            System.out.println("ADDITIONAL CONTEXT");
            System.out.println(question.getContext());
        }

        System.out.println("----------------------------------------");
    }

    /**
     * Displays practice instructions appropriate to the interview question type.
     *
     * @param question the current interview question
     */
    private void displayPracticeInstructions(InterviewQuestion question) {

        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("HOW TO APPROACH THIS QUESTION");
        System.out.println("----------------------------------------");

        switch (question.getQuestionType()) {

            case "CODING_CHALLENGE":
                System.out.println("1. Think through the problem before writing code.");
                System.out.println("2. Explain your proposed solution and trade-offs.");
                System.out.println("3. Consider edge cases.");
                System.out.println("4. Discuss time and space complexity.");
                break;

            case "KNOWLEDGE_CHECK":
                System.out.println("1. Explain the concept in your own words.");
                System.out.println("2. Provide an example where appropriate.");
                System.out.println("3. Discuss advantages, limitations, and trade-offs.");
                break;

            case "MOCK_INTERVIEW":
                System.out.println("1. Take a moment to organize your response.");
                System.out.println("2. Use STAR: Situation, Task, Action, Result.");
                System.out.println("3. Emphasize your own contributions.");
                System.out.println("4. Be prepared for follow-up questions.");
                break;

            default:
                System.out.println("Think through your answer before revealing the guidance.");
                break;
        }

        System.out.println("----------------------------------------");
    }

    /**
     * Encourages the user to attempt the question before viewing assistance.
     *
     * @param question the current interview question
     */
    private void encourageIndependentPractice(InterviewQuestion question) {

        System.out.println();

        switch (question.getQuestionType()) {

            case "CODING_CHALLENGE":
                System.out.println("Before viewing the hints or solution:");
                System.out.println("Try writing your own solution first.");
                System.out.println("Consider edge cases and time complexity.");
                break;

            case "KNOWLEDGE_CHECK":
                System.out.println("Before viewing the explanation:");
                System.out.println("Try explaining this concept in your own words.");
                ThinkAboutIt();
                break;

            case "MOCK_INTERVIEW":
                System.out.println("Before viewing the suggested response:");
                System.out.println("Take a moment to formulate your own answer.");
                System.out.println("Use your own experiences whenever possible.");
                break;

            default:
                System.out.println("Take a moment to consider your answer.");
                break;
        }

        System.out.println();
        System.out.print("Press Enter when you are ready to continue...");
        scanner.nextLine();
    }

    /**
     * Displays a brief reminder to think through a knowledge question.
     */
    private void ThinkAboutIt() {
        System.out.println("Think about an example that demonstrates the concept.");
    }

    /**
     * Displays the available actions using labels appropriate to the
     * current interview question type.
     *
     * @param question the current interview question
     * @return the user's selection
     */
    private int displayQuestionMenu(InterviewQuestion question) {

        System.out.println();

        switch (question.getQuestionType()) {

            case "CODING_CHALLENGE":
                System.out.println("1. View Hints");
                System.out.println("2. View Expected Approach");
                System.out.println("3. View Sample Code");
                System.out.println("4. View Evaluation Criteria");
                System.out.println("5. View Follow-up Questions");
                break;

            case "KNOWLEDGE_CHECK":
                System.out.println("1. View Hints");
                System.out.println("2. View Expected Explanation");
                System.out.println("3. View Example Answer");
                System.out.println("4. View Evaluation Criteria");
                System.out.println("5. View Follow-up Questions");
                break;

            case "MOCK_INTERVIEW":
                System.out.println("1. View Answer Guidance");
                System.out.println("2. View Expected Answer Structure");
                System.out.println("3. View Sample Response");
                System.out.println("4. View Evaluation Criteria");
                System.out.println("5. View Follow-up Questions");
                break;

            default:
                System.out.println("1. View Hints");
                System.out.println("2. View Expected Approach");
                System.out.println("3. View Sample Solution");
                System.out.println("4. View Evaluation Criteria");
                System.out.println("5. View Follow-up Questions");
                break;
        }

        System.out.println("6. Next Question");
        System.out.println("0. Return to Previous Menu");
        System.out.println("----------------------------------------");

        return readSelection(6);
    }

    /**
     * Displays the available hints for an interview question.
     *
     * @param question the interview question
     */
    private void displayHints(InterviewQuestion question) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("                  HINTS");
        System.out.println("========================================");

        List<String> hints = question.getHints();

        if (hints == null || hints.isEmpty()) {
            System.out.println("No hints are available for this question.");
            return;
        }

        for (int i = 0; i < hints.size(); i++) {
            System.out.println((i + 1) + ". " + hints.get(i));
        }

        System.out.println("----------------------------------------");
        pause();
    }

    /**
     * Displays the expected approach for answering the question.
     *
     * @param question the interview question
     */
    private void displayExpectedApproach(InterviewQuestion question) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          EXPECTED APPROACH");
        System.out.println("========================================");

        displayContent(question.getExpectedApproach());
        pause();
    }

    /**
     * Displays the sample solution for the question.
     *
     * @param question the interview question
     */
    private void displaySampleSolution(InterviewQuestion question) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("           SAMPLE SOLUTION");
        System.out.println("========================================");

        displayContent(question.getSampleSolution());
        pause();
    }

    /**
     * Displays the criteria used to evaluate an interview response.
     *
     * @param question the interview question
     */
    private void displayEvaluationCriteria(InterviewQuestion question) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("        EVALUATION CRITERIA");
        System.out.println("========================================");

        List<String> criteria = question.getEvaluationCriteria();

        if (criteria == null || criteria.isEmpty()) {
            System.out.println("No evaluation criteria are available.");
            return;
        }

        for (String criterion : criteria) {
            System.out.println("- " + criterion);
        }

        System.out.println("----------------------------------------");
        pause();
    }

    /**
     * Displays additional questions an interviewer might ask.
     *
     * @param question the interview question
     */
    private void displayFollowUpQuestions(InterviewQuestion question) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("       FOLLOW-UP QUESTIONS");
        System.out.println("========================================");

        List<String> followUpQuestions = question.getFollowUpQuestions();

        if (followUpQuestions == null || followUpQuestions.isEmpty()) {
            System.out.println("No follow-up questions are available.");
            return;
        }

        for (int i = 0; i < followUpQuestions.size(); i++) {
            System.out.println((i + 1) + ". "
                    + followUpQuestions.get(i));
        }

        System.out.println("----------------------------------------");
        pause();
    }

    /**
     * Displays optional text content when available.
     *
     * @param content the content to display
     */
    private void displayContent(String content) {

        if (content == null || content.isBlank()) {
            System.out.println("No additional information is available.");
        } else {
            System.out.println(content);
        }

        System.out.println("----------------------------------------");
    }

    /**
     * Pauses the session until the user presses Enter.
     */
    private void pause() {

        System.out.println();
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Reads and validates a numeric selection.
     *
     * @param maximumSelection the highest valid selection
     * @return the validated selection
     */
    private int readSelection(int maximumSelection) {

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
                System.out.println(
                        "Invalid selection. Please enter a number.");
            }
        }
    }
}
