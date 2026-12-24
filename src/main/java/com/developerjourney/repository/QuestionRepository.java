
package com.developerjourney.repository;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import com.developerjourney.model.Question;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Provides access to learning questions stored in JSON resources.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class QuestionRepository {

    private final ObjectMapper objectMapper;

    /**
     * Creates a question repository.
     *
     * @param objectMapper Jackson object mapper used to deserialize JSON
     */
    public QuestionRepository(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Loads questions from a JSON file located in the application classpath.
     *
     * @param resourcePath path to the JSON resource
     * @return list of questions loaded from the resource
     * @throws IOException if the resource cannot be read or parsed
     */
    public List<Question> loadQuestions(String resourcePath) throws IOException {

        InputStream inputStream =
                QuestionRepository.class.getResourceAsStream(resourcePath);

        if (inputStream == null) {
            throw new FileNotFoundException(
                    "Question resource not found: " + resourcePath);
        }

        try (inputStream) {
            return objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Question>>() {
                    });
        }
    }
}
