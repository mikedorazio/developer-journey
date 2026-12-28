
package com.developerjourney.repository;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import com.developerjourney.model.Lesson;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Repository responsible for loading educational lessons from JSON
 * resources.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LessonRepository {

    private final ObjectMapper objectMapper;

    /**
     * Creates a lesson repository.
     *
     * @param objectMapper Jackson object mapper used to deserialize lessons
     */
    public LessonRepository(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Loads lessons from a JSON resource on the classpath.
     *
     * @param resourcePath classpath location of the JSON resource
     * @return list of lessons loaded from the resource
     * @throws IOException if the resource cannot be found or read
     */
    public List<Lesson> loadLessons(String resourcePath)
            throws IOException {

        InputStream inputStream =
                LessonRepository.class.getResourceAsStream(resourcePath);

        if (inputStream == null) {
            throw new FileNotFoundException(
                    "Lesson resource not found: " + resourcePath);
        }

        try (inputStream) {
            return objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Lesson>>() {
                    });
        }
    }
}
