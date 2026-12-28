
package com.developerjourney.service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import com.developerjourney.model.InterviewQuestion;

/**
 * Provides business logic for organizing and filtering interview questions.
 *
 * @author Developer Journey
 */
public class InterviewService {

    /**
     * Returns the distinct categories represented in the supplied questions.
     *
     * @param questions the available interview questions
     * @return the distinct categories in their original order
     */
    public List<String> getCategories(List<InterviewQuestion> questions) {

        Set<String> categories = new LinkedHashSet<>();

        for (InterviewQuestion question : questions) {
            if (question.getCategory() != null) {
                categories.add(question.getCategory());
            }
        }

        return new ArrayList<>(categories);
    }

    /**
     * Returns the distinct topics available within a category.
     *
     * @param questions the available interview questions
     * @param category  the category to search
     * @return the distinct topics in their original order
     */
    public List<String> getTopics(
            List<InterviewQuestion> questions,
            String category) {

        Set<String> topics = new LinkedHashSet<>();

        for (InterviewQuestion question : questions) {
            if (category.equalsIgnoreCase(question.getCategory())
                    && question.getTopic() != null) {
                topics.add(question.getTopic());
            }
        }

        return new ArrayList<>(topics);
    }

    /**
     * Returns the distinct difficulty levels available for a category and topic.
     *
     * @param questions the available interview questions
     * @param category  the category to search
     * @param topic     the topic to search
     * @return the distinct difficulty levels in their original order
     */
    public List<String> getDifficulties(
            List<InterviewQuestion> questions,
            String category,
            String topic) {

        Set<String> difficulties = new LinkedHashSet<>();

        for (InterviewQuestion question : questions) {
            if (category.equalsIgnoreCase(question.getCategory())
                    && topic.equalsIgnoreCase(question.getTopic())
                    && question.getDifficulty() != null) {
                difficulties.add(question.getDifficulty());
            }
        }

        return new ArrayList<>(difficulties);
    }

    /**
     * Filters interview questions using the supplied criteria.
     *
     * <p>
     * Any filter that is null or blank is ignored.
     * </p>
     *
     * @param questions    the available interview questions
     * @param category     the optional category filter
     * @param topic        the optional topic filter
     * @param difficulty   the optional difficulty filter
     * @param questionType the optional question type filter
     * @return the questions matching all supplied filters
     */
    public List<InterviewQuestion> filterQuestions(
            List<InterviewQuestion> questions,
            String category,
            String topic,
            String difficulty,
            String questionType) {

        List<InterviewQuestion> filteredQuestions = new ArrayList<>();

        for (InterviewQuestion question : questions) {

            if (matchesFilter(question.getCategory(), category)
                    && matchesFilter(question.getTopic(), topic)
                    && matchesFilter(question.getDifficulty(), difficulty)
                    && matchesFilter(question.getQuestionType(), questionType)) {

                filteredQuestions.add(question);
            }
        }

        return filteredQuestions;
    }

    /**
     * Returns the distinct difficulty levels available for a category.
     *
     * @param questions the complete collection of interview questions
     * @param category  the selected question category
     * @return distinct difficulty levels in their original encounter order
     */
    public List<String> getDifficulties(
            List<InterviewQuestion> questions,
            String category) {

        return questions.stream()
                .filter(question -> question.getCategory().equalsIgnoreCase(category))
                .map(InterviewQuestion::getDifficulty)
                .distinct()
                .toList();
    }

    /**
     * Determines whether a value matches an optional filter.
     *
     * @param value  the value being evaluated
     * @param filter the optional filter
     * @return true if the filter is blank or matches the value
     */
    private boolean matchesFilter(String value, String filter) {

        return filter == null
                || filter.isBlank()
                || (value != null && value.equalsIgnoreCase(filter));
    }
}
