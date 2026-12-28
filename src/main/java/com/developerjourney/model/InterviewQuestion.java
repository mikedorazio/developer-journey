
package com.developerjourney.model;

import java.util.List;

/**
 * Represents an interview question used to help prepare a candidate for
 * entry-level and junior software developer interviews.
 *
 * <p>An interview question may be a knowledge check, coding challenge,
 * or mock interview question. Depending on the question type, some fields
 * may not be applicable.</p>
 *
 * @author Developer Journey
 */
public class InterviewQuestion {

    private String id;
    private String category;
    private String topic;
    private String difficulty;
    private String questionType;
    private String title;
    private String question;
    private String context;
    private List<String> hints;
    private String expectedApproach;
    private String sampleSolution;
    private List<String> evaluationCriteria;
    private List<String> followUpQuestions;
    private int estimatedMinutes;

    /**
     * Default constructor required for JSON deserialization.
     */
    public InterviewQuestion() {
    }

    /**
     * Returns the unique interview question identifier.
     *
     * @return the question ID
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique interview question identifier.
     *
     * @param id the question ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the interview question category.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the interview question category.
     *
     * @param category the category
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Returns the interview question topic.
     *
     * @return the topic
     */
    public String getTopic() {
        return topic;
    }

    /**
     * Sets the interview question topic.
     *
     * @param topic the topic
     */
    public void setTopic(String topic) {
        this.topic = topic;
    }

    /**
     * Returns the question difficulty.
     *
     * @return the difficulty
     */
    public String getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the question difficulty.
     *
     * @param difficulty the difficulty
     */
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Returns the question type.
     *
     * @return the question type
     */
    public String getQuestionType() {
        return questionType;
    }

    /**
     * Sets the question type.
     *
     * @param questionType the question type
     */
    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    /**
     * Returns the question title.
     *
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the question title.
     *
     * @param title the title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the interview question text.
     *
     * @return the question
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Sets the interview question text.
     *
     * @param question the question
     */
    public void setQuestion(String question) {
        this.question = question;
    }

    /**
     * Returns the additional question context.
     *
     * @return the context
     */
    public String getContext() {
        return context;
    }

    /**
     * Sets the additional question context.
     *
     * @param context the context
     */
    public void setContext(String context) {
        this.context = context;
    }

    /**
     * Returns the hints available for the question.
     *
     * @return the list of hints
     */
    public List<String> getHints() {
        return hints;
    }

    /**
     * Sets the hints available for the question.
     *
     * @param hints the list of hints
     */
    public void setHints(List<String> hints) {
        this.hints = hints;
    }

    /**
     * Returns the expected approach to solving the question.
     *
     * @return the expected approach
     */
    public String getExpectedApproach() {
        return expectedApproach;
    }

    /**
     * Sets the expected approach to solving the question.
     *
     * @param expectedApproach the expected approach
     */
    public void setExpectedApproach(String expectedApproach) {
        this.expectedApproach = expectedApproach;
    }

    /**
     * Returns a sample solution or answer.
     *
     * @return the sample solution
     */
    public String getSampleSolution() {
        return sampleSolution;
    }

    /**
     * Sets a sample solution or answer.
     *
     * @param sampleSolution the sample solution
     */
    public void setSampleSolution(String sampleSolution) {
        this.sampleSolution = sampleSolution;
    }

    /**
     * Returns the criteria used to evaluate an answer.
     *
     * @return the evaluation criteria
     */
    public List<String> getEvaluationCriteria() {
        return evaluationCriteria;
    }

    /**
     * Sets the criteria used to evaluate an answer.
     *
     * @param evaluationCriteria the evaluation criteria
     */
    public void setEvaluationCriteria(List<String> evaluationCriteria) {
        this.evaluationCriteria = evaluationCriteria;
    }

    /**
     * Returns additional questions an interviewer might ask.
     *
     * @return the follow-up questions
     */
    public List<String> getFollowUpQuestions() {
        return followUpQuestions;
    }

    /**
     * Sets additional questions an interviewer might ask.
     *
     * @param followUpQuestions the follow-up questions
     */
    public void setFollowUpQuestions(List<String> followUpQuestions) {
        this.followUpQuestions = followUpQuestions;
    }

    /**
     * Returns the estimated time needed to work through the question.
     *
     * @return the estimated time in minutes
     */
    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    /**
     * Sets the estimated time needed to work through the question.
     *
     * @param estimatedMinutes the estimated time in minutes
     */
    public void setEstimatedMinutes(int estimatedMinutes) {
        this.estimatedMinutes = estimatedMinutes;
    }
}
