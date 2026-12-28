
package com.developerjourney;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import com.developerjourney.model.Question;
import com.developerjourney.repository.QuestionRepository;
import com.developerjourney.service.QuizService;
import com.developerjourney.ui.CategoryMenu;
import com.developerjourney.ui.MainMenu;
import com.developerjourney.ui.QuizRunner;
import com.developerjourney.model.InterviewQuestion;
import com.developerjourney.repository.InterviewQuestionRepository;
import com.developerjourney.service.InterviewService;
import com.developerjourney.ui.InterviewMenu;
import com.developerjourney.ui.InterviewRunner;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.LinkedHashMap;

import com.developerjourney.model.Lesson;
import com.developerjourney.repository.LessonRepository;
import com.developerjourney.service.LearningCenterService;
import com.developerjourney.ui.LearningCenterMenu;
import com.developerjourney.ui.LessonSelectionMenu;
import com.developerjourney.ui.LessonViewer;

/**
 * Entry point for the Developer Journey learning application.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class DeveloperJourneyApplication {

    /**
     * Starts the Developer Journey application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        ObjectMapper objectMapper = new ObjectMapper();

        QuestionRepository questionRepository = new QuestionRepository(objectMapper);

        try (Scanner scanner = new Scanner(System.in)) {

            MainMenu mainMenu = new MainMenu(scanner);
            CategoryMenu categoryMenu = new CategoryMenu(scanner);

            LessonRepository lessonRepository = new LessonRepository(objectMapper);

            LearningCenterService learningCenterService = new LearningCenterService(lessonRepository);

            LearningCenterMenu learningCenterMenu = new LearningCenterMenu(scanner);

            LessonSelectionMenu lessonSelectionMenu = new LessonSelectionMenu(scanner);

            InterviewQuestionRepository interviewQuestionRepository = new InterviewQuestionRepository(objectMapper);

            InterviewService interviewService = new InterviewService();

            InterviewMenu interviewMenu = new InterviewMenu(scanner);

            InterviewRunner interviewRunner = new InterviewRunner(scanner);

            LessonViewer lessonViewer = new LessonViewer(scanner);

            QuizService quizService = new QuizService();
            QuizRunner quizRunner = new QuizRunner(scanner, quizService);

            Map<String, List<Question>> incorrectQuestions = new HashMap<>();

            boolean running = true;

            while (running) {

                int selection = mainMenu.display();

                switch (selection) {

                    case 1:
                        runCategoryQuiz(
                                questionRepository,
                                categoryMenu,
                                quizRunner,
                                incorrectQuestions,
                                "/questions/java-fundamentals.json",
                                "Java Fundamentals");
                        break;

                    case 2:
                        runCategoryQuiz(
                                questionRepository,
                                categoryMenu,
                                quizRunner,
                                incorrectQuestions,
                                "/questions/object-oriented-programming.json",
                                "Object-Oriented Programming");
                        break;

                    case 3:
                        runCategoryQuiz(
                                questionRepository,
                                categoryMenu,
                                quizRunner,
                                incorrectQuestions,
                                "/questions/git-fundamentals.json",
                                "Git and Version Control");
                        break;

                    case 4:
                        runCategoryQuiz(
                                questionRepository,
                                categoryMenu,
                                quizRunner,
                                incorrectQuestions,
                                "/questions/sql-fundamentals.json",
                                "SQL and Databases");
                        break;

                    case 5:
                        runLearningCenter(
                                learningCenterService,
                                learningCenterMenu,
                                lessonSelectionMenu,
                                lessonViewer);
                        break;

                    case 6:
                        runCategoryQuiz(
                                questionRepository,
                                categoryMenu,
                                quizRunner,
                                incorrectQuestions,
                                "/questions/java-se-25-certification.json",
                                "Java SE 25 Certification Practice");
                        break;

                    case 7:
                        runInterviewQuestions(
                                interviewQuestionRepository,
                                interviewService,
                                interviewMenu,
                                interviewRunner);
                        break;

                    case 0:
                        System.out.println();
                        System.out.println(
                                "Thank you for using Developer Journey!");
                        running = false;
                        break;

                    default:
                        System.out.println("Unexpected menu selection.");
                        break;
                }
            }
        }
    }

    /**
     * Runs the Learning Center navigation and lesson viewing experience.
     *
     * @param learningCenterService service used to retrieve lessons
     * @param learningCenterMenu    menu used to select learning categories
     * @param lessonSelectionMenu   menu used to select individual lessons
     * @param lessonViewer          component used to display lesson content
     */
    private static void runLearningCenter(
            LearningCenterService learningCenterService,
            LearningCenterMenu learningCenterMenu,
            LessonSelectionMenu lessonSelectionMenu,
            LessonViewer lessonViewer) {

        Map<String, String> lessonResources = new LinkedHashMap<>();

        lessonResources.put(
                "Java Fundamentals",
                "/lessons/java/java-fundamentals.json");

        List<String> categories = new ArrayList<>(lessonResources.keySet());

        while (true) {

            int categorySelection = learningCenterMenu.display(categories);

            if (categorySelection == 0) {
                return;
            }

            if (categorySelection < 0) {
                continue;
            }

            String selectedCategory = categories.get(categorySelection - 1);

            String resourcePath = lessonResources.get(selectedCategory);

            try {

                List<Lesson> lessons = learningCenterService.getLessonsByCategory(
                        resourcePath,
                        selectedCategory);

                if (lessons.isEmpty()) {
                    System.out.println(
                            "No lessons are currently available.");
                    continue;
                }

                while (true) {

                    int lessonSelection = lessonSelectionMenu.display(lessons);

                    if (lessonSelection == 0) {
                        break;
                    }

                    if (lessonSelection < 0) {
                        continue;
                    }

                    Lesson selectedLesson = lessons.get(lessonSelection - 1);

                    lessonViewer.display(selectedLesson);
                }

            } catch (IOException exception) {

                System.out.println(
                        "Error loading lessons: "
                                + exception.getMessage());
            }
        }
    }

    /**
     * Loads a question bank, displays its category menu, and starts
     * the selected quiz.
     *
     * Supports selecting a quiz by difficulty first or by topic first.
     *
     * @param questionRepository repository used to load questions
     * @param categoryMenu       menu used to select a quiz or topic
     * @param quizRunner         component used to run the quiz
     * @param incorrectQuestions incorrect answers grouped by quiz scope
     * @param resourcePath       classpath location of the question bank
     * @param categoryName       name of the learning category
     */
    private static void runCategoryQuiz(
            QuestionRepository questionRepository,
            CategoryMenu categoryMenu,
            QuizRunner quizRunner,
            Map<String, List<Question>> incorrectQuestions,
            String resourcePath,
            String categoryName) {

        try {

            List<Question> questions = questionRepository.loadQuestions(resourcePath);

            if (questions.isEmpty()) {
                System.out.println("No questions are available.");
                return;
            }

            Set<String> topicSet = new LinkedHashSet<>();
            Set<String> difficultySet = new LinkedHashSet<>();

            for (Question question : questions) {
                topicSet.add(question.getTopic());
                difficultySet.add(question.getDifficulty());
            }

            List<String> topics = new ArrayList<>(topicSet);
            List<String> difficulties = getOrderedDifficulties(difficultySet);

            while (true) {

                boolean hasIncorrect = hasIncorrectAnswers(categoryName, incorrectQuestions);

                int selection = categoryMenu.display(
                        categoryName,
                        topics,
                        difficulties,
                        hasIncorrect);

                if (selection == 0) {
                    return;
                }

                int reviewOption = 3 + difficulties.size();
                int topicStartOption = reviewOption + 1;

                List<Question> selectedQuestions;
                String quizTitle = categoryName;
                String quizScope;

                // Entire question bank.
                if (selection == 1 || selection == 2) {

                    selectedQuestions = new ArrayList<>(questions);
                    quizScope = "ALL";

                    if (selection == 2) {
                        Collections.shuffle(selectedQuestions);
                        quizTitle += " - Randomized";
                    }

                    // Difficulty selected first.
                } else if (selection >= 3 && selection < reviewOption) {

                    String selectedDifficulty = difficulties.get(selection - 3);

                    List<String> availableTopics = getTopicsForDifficulty(questions, selectedDifficulty);

                    int submenuSelection = categoryMenu.displayDifficultyMenu(
                            categoryName,
                            selectedDifficulty,
                            availableTopics);

                    if (submenuSelection == 0) {
                        continue;
                    }

                    if (submenuSelection == 1) {

                        selectedQuestions = filterQuestions(
                                questions,
                                null,
                                selectedDifficulty);

                        quizTitle += " - " + selectedDifficulty;
                        quizScope = "DIFFICULTY-" + selectedDifficulty;

                    } else {

                        String selectedTopic = availableTopics.get(submenuSelection - 2);

                        selectedQuestions = filterQuestions(
                                questions,
                                selectedTopic,
                                selectedDifficulty);

                        quizTitle += " - " + selectedDifficulty
                                + " - " + selectedTopic;

                        quizScope = "TOPIC-" + selectedTopic
                                + "-DIFFICULTY-" + selectedDifficulty;
                    }

                    // Review incorrect answers.
                } else if (selection == reviewOption) {

                    selectedQuestions = getIncorrectQuestions(
                            categoryName,
                            incorrectQuestions);

                    quizTitle += " - Review Incorrect Answers";
                    quizScope = "REVIEW";

                    // Topic selected first.
                } else {

                    String selectedTopic = topics.get(selection - topicStartOption);

                    List<String> availableDifficulties = getDifficultiesForTopic(questions, selectedTopic);

                    int submenuSelection = categoryMenu.displayTopicMenu(
                            selectedTopic,
                            availableDifficulties);

                    if (submenuSelection == 0) {
                        continue;
                    }

                    if (submenuSelection == 1) {

                        selectedQuestions = filterQuestions(
                                questions,
                                selectedTopic,
                                null);

                        quizTitle += " - " + selectedTopic;
                        quizScope = "TOPIC-" + selectedTopic;

                    } else {

                        String selectedDifficulty = availableDifficulties.get(submenuSelection - 2);

                        selectedQuestions = filterQuestions(
                                questions,
                                selectedTopic,
                                selectedDifficulty);

                        quizTitle += " - " + selectedTopic
                                + " - " + selectedDifficulty;

                        quizScope = "TOPIC-" + selectedTopic
                                + "-DIFFICULTY-" + selectedDifficulty;
                    }
                }

                List<Question> remainingIncorrect = quizRunner.run(selectedQuestions, quizTitle);

                if (remainingIncorrect != null) {

                    if ("ALL".equals(quizScope)
                            || "REVIEW".equals(quizScope)) {

                        removeCategoryIncorrectQuestions(
                                categoryName,
                                incorrectQuestions);
                    }

                    storeIncorrectQuestions(
                            categoryName,
                            quizScope,
                            remainingIncorrect,
                            incorrectQuestions);
                }

                return;
            }

        } catch (IOException exception) {

            System.out.println(
                    "Error loading questions: " + exception.getMessage());
        }
    }

    /**
     * Returns available difficulty levels in beginner-to-advanced order.
     *
     * @param availableDifficulties difficulty levels found in the question bank
     * @return ordered difficulty levels
     */
    private static List<String> getOrderedDifficulties(
            Set<String> availableDifficulties) {

        List<String> ordered = new ArrayList<>();

        for (String difficulty : List.of("BEGINNER", "INTERMEDIATE", "ADVANCED")) {

            for (String available : availableDifficulties) {

                if (difficulty.equalsIgnoreCase(available)) {
                    ordered.add(difficulty);
                    break;
                }
            }
        }

        return ordered;
    }

    /**
     * Creates a storage key for incorrect questions.
     *
     * @param categoryName learning category
     * @param scope        quiz scope
     * @param difficulty   difficulty level
     * @return unique storage key
     */
    private static String createIncorrectKey(
            String categoryName,
            String scope,
            String difficulty) {

        return categoryName + "|" + scope + "|" + difficulty;
    }

    /**
     * Stores incorrect questions by category, quiz scope, and difficulty.
     *
     * @param categoryName       learning category
     * @param scope              quiz scope
     * @param questions          incorrectly answered questions
     * @param incorrectQuestions storage map
     */
    private static void storeIncorrectQuestions(
            String categoryName,
            String scope,
            List<Question> questions,
            Map<String, List<Question>> incorrectQuestions) {

        Map<String, List<Question>> grouped = new HashMap<>();

        for (Question question : questions) {

            String key = createIncorrectKey(
                    categoryName,
                    scope,
                    question.getDifficulty());

            grouped.computeIfAbsent(key, ignored -> new ArrayList<>())
                    .add(question);
        }

        for (Map.Entry<String, List<Question>> entry : grouped.entrySet()) {
            incorrectQuestions.put(entry.getKey(), entry.getValue());
        }
    }

    /**
     * Retrieves all stored incorrect questions for a category.
     *
     * @param categoryName       learning category
     * @param incorrectQuestions storage map
     * @return combined incorrect questions
     */
    private static List<Question> getIncorrectQuestions(
            String categoryName,
            Map<String, List<Question>> incorrectQuestions) {

        List<Question> result = new ArrayList<>();

        String prefix = categoryName + "|";

        for (Map.Entry<String, List<Question>> entry : incorrectQuestions.entrySet()) {

            if (entry.getKey().startsWith(prefix)) {
                result.addAll(entry.getValue());
            }
        }

        return result;
    }

    /**
     * Determines whether a category has any stored incorrect answers.
     *
     * @param categoryName       learning category
     * @param incorrectQuestions storage map
     * @return true if incorrect answers exist
     */
    private static boolean hasIncorrectAnswers(
            String categoryName,
            Map<String, List<Question>> incorrectQuestions) {

        return !getIncorrectQuestions(
                categoryName,
                incorrectQuestions).isEmpty();
    }

    /**
     * Removes all stored incorrect questions for a category.
     *
     * @param categoryName       learning category
     * @param incorrectQuestions storage map
     */
    private static void removeCategoryIncorrectQuestions(
            String categoryName,
            Map<String, List<Question>> incorrectQuestions) {

        String prefix = categoryName + "|";

        incorrectQuestions.keySet().removeIf(
                key -> key.startsWith(prefix));
    }

    /**
     * Returns topics containing questions at the selected difficulty.
     *
     * @param questions  complete question bank
     * @param difficulty selected difficulty
     * @return available topics in their original question-bank order
     */
    private static List<String> getTopicsForDifficulty(
            List<Question> questions,
            String difficulty) {

        Set<String> topics = new LinkedHashSet<>();

        for (Question question : questions) {
            if (question.getDifficulty().equalsIgnoreCase(difficulty)) {
                topics.add(question.getTopic());
            }
        }

        return new ArrayList<>(topics);
    }

    /**
     * Returns difficulty levels available for the selected topic.
     *
     * @param questions complete question bank
     * @param topic     selected topic
     * @return available difficulty levels in standard order
     */
    private static List<String> getDifficultiesForTopic(
            List<Question> questions,
            String topic) {

        Set<String> difficulties = new LinkedHashSet<>();

        for (Question question : questions) {
            if (question.getTopic().equals(topic)) {
                difficulties.add(question.getDifficulty());
            }
        }

        return getOrderedDifficulties(difficulties);
    }

    /**
     * Filters questions by optional topic and difficulty criteria.
     *
     * @param questions  complete question bank
     * @param topic      topic to select, or null for all topics
     * @param difficulty difficulty to select, or null for all difficulties
     * @return questions matching the supplied criteria
     */
    private static List<Question> filterQuestions(
            List<Question> questions,
            String topic,
            String difficulty) {

        List<Question> filtered = new ArrayList<>();

        for (Question question : questions) {

            boolean matchesTopic = topic == null || question.getTopic().equals(topic);

            boolean matchesDifficulty = difficulty == null
                    || question.getDifficulty()
                            .equalsIgnoreCase(difficulty);

            if (matchesTopic && matchesDifficulty) {
                filtered.add(question);
            }
        }

        return filtered;
    }

    /**
     * Loads the interview question banks and runs the interview preparation
     * navigation and practice experience.
     *
     * @param repository repository used to load interview questions
     * @param service    service used to organize and filter questions
     * @param menu       menu used to navigate interview categories and topics
     * @param runner     component used to present interview questions
     */
    private static void runInterviewQuestions(
            InterviewQuestionRepository repository,
            InterviewService service,
            InterviewMenu menu,
            InterviewRunner runner) {

        List<String> resourcePaths = List.of(
                "/interview-questions/coding-and-problem-solving.json",
                "/interview-questions/databases-and-backend.json",
                "/interview-questions/debugging-and-code-analysis.json",
                "/interview-questions/engineering-design.json",
                "/interview-questions/java-and-oop.json",
                "/interview-questions/behavioral-and-situational.json");

        List<InterviewQuestion> questions = new ArrayList<>();

        try {

            for (String resourcePath : resourcePaths) {
                questions.addAll(repository.loadQuestions(resourcePath));
            }

        } catch (IOException exception) {

            System.out.println(
                    "Error loading interview questions: "
                            + exception.getMessage());
            return;
        }

        if (questions.isEmpty()) {
            System.out.println("No interview questions are available.");
            return;
        }

        List<String> categories = service.getCategories(questions);

        while (true) {

            int categorySelection = menu.displayCategories(categories);

            if (categorySelection == 0) {
                return;
            }

            String selectedCategory = categories.get(categorySelection - 1);

            List<String> topics = service.getTopics(questions, selectedCategory);

            int topicSelection = menu.displayTopics(selectedCategory, topics);

            if (topicSelection == 0) {
                continue;
            }

            // The user selected all topics in this category.
            if (topicSelection == 1) {

                List<InterviewQuestion> selectedQuestions = service.filterQuestions(
                        questions,
                        selectedCategory,
                        null,
                        null,
                        null);

                runner.run(selectedQuestions);

                continue;
            }

            String selectedTopic = topics.get(topicSelection - 2);

            List<String> difficulties = service.getDifficulties(
                    questions,
                    selectedCategory,
                    selectedTopic);

            int difficultySelection = menu.displayDifficulties(
                    selectedTopic,
                    difficulties);

            if (difficultySelection == 0) {
                continue;
            }

            String selectedDifficulty = null;

            if (difficultySelection > 1) {
                selectedDifficulty = difficulties.get(difficultySelection - 2);
            }

            List<InterviewQuestion> selectedQuestions = service.filterQuestions(
                    questions,
                    selectedCategory,
                    selectedTopic,
                    selectedDifficulty,
                    null);

            runner.run(selectedQuestions);
        }
    }

}
