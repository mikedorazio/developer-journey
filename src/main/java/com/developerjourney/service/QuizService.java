
package com.developerjourney.service;

import com.developerjourney.model.Question;

/**
 * Provides business logic for evaluating quiz answers.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class QuizService {

    /**
     * Determines whether the selected answer is correct.
     *
     * @param question the question being answered
     * @param selectedAnswer the zero-based index of the selected answer
     * @return true if the selected answer is correct; otherwise false
     */
    public boolean isCorrect(Question question, int selectedAnswer) {
        return question.getCorrectAnswer() == selectedAnswer;
    }
}
