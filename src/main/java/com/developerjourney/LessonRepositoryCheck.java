package com.developerjourney;

import java.io.IOException;
import java.util.List;

import com.developerjourney.model.Lesson;
import com.developerjourney.repository.LessonRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Temporary application used to verify lesson JSON loading.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LessonRepositoryCheck {

    /**
     * Loads the Java fundamentals lessons and displays their basic details.
     *
     * @param args command-line arguments
     * @throws IOException if the lesson resource cannot be loaded
     */
    public static void main(String[] args) throws IOException {

        ObjectMapper objectMapper = new ObjectMapper();

        LessonRepository lessonRepository =
                new LessonRepository(objectMapper);

        List<Lesson> lessons = lessonRepository.loadLessons(
                "/lessons/java/java-fundamentals.json");

        System.out.println("Lessons loaded: " + lessons.size());

        for (Lesson lesson : lessons) {
            System.out.println("------------------------------");
            System.out.println("ID: " + lesson.getId());
            System.out.println("Title: " + lesson.getTitle());
            System.out.println("Topic: " + lesson.getTopic());
            System.out.println("Difficulty: " + lesson.getDifficulty());
            System.out.println("Sections: " + lesson.getSections().size());
            System.out.println("Key Takeaways: "
                    + lesson.getKeyTakeaways().size());
        }
    }
}