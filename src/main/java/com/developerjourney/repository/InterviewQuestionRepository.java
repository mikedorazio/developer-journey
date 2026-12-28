
package com.developerjourney.repository;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import com.developerjourney.model.InterviewQuestion;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Repository responsible for loading interview questions from JSON resources.
 *
 * @author Developer Journey
 */
public class InterviewQuestionRepository {

    private final ObjectMapper objectMapper;

    /**
     * Constructs the repository using the supplied Jackson ObjectMapper.
     *
     * @param objectMapper the ObjectMapper used to deserialize JSON resources
     */
    public InterviewQuestionRepository(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Loads interview questions from a JSON resource on the classpath.
     *
     * @param resourcePath the classpath location of the JSON resource
     * @return a list of interview questions
     * @throws IOException if the resource cannot be read or its JSON is invalid
     */
    public List<InterviewQuestion> loadQuestions(String resourcePath) throws IOException {

        InputStream inputStream =
                InterviewQuestionRepository.class.getResourceAsStream(resourcePath);

        if (inputStream == null) {
            throw new FileNotFoundException(
                    "Interview question resource not found: " + resourcePath);
        }

        try (inputStream) {
            return objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<InterviewQuestion>>() {
                    });
        }
    }
}
