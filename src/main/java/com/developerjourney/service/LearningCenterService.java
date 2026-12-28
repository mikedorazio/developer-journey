package com.developerjourney.service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import com.developerjourney.model.Lesson;
import com.developerjourney.repository.LessonRepository;

/**
 * Provides access to educational lessons within the Learning Center.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LearningCenterService {

    private final LessonRepository lessonRepository;

    /**
     * Creates the Learning Center service.
     *
     * @param lessonRepository repository used to load lesson resources
     */
    public LearningCenterService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    /**
     * Retrieves lessons for a specified category.
     *
     * @param resourcePath classpath location of the lesson JSON resource
     * @param category category to retrieve
     * @return lessons belonging to the specified category
     * @throws IOException if the lesson resource cannot be loaded
     */
    public List<Lesson> getLessonsByCategory(
            String resourcePath, String category) throws IOException {

        List<Lesson> lessons =
                lessonRepository.loadLessons(resourcePath);

        return lessons.stream()
                .filter(lesson -> lesson.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    /**
     * Retrieves lessons for a specified topic within a category.
     *
     * @param resourcePath classpath location of the lesson JSON resource
     * @param category category to retrieve
     * @param topic topic to retrieve
     * @return lessons matching the specified category and topic
     * @throws IOException if the lesson resource cannot be loaded
     */
    public List<Lesson> getLessonsByTopic(
            String resourcePath, String category, String topic)
            throws IOException {

        List<Lesson> lessons = getLessonsByCategory(resourcePath, category);

        return lessons.stream()
                .filter(lesson -> lesson.getTopic().equalsIgnoreCase(topic))
                .collect(Collectors.toList());
    }
}