
package com.developerjourney.model;

import java.util.List;

/**
 * Represents an educational lesson within Developer Journey.
 *
 * A lesson contains metadata, an introduction, individual content
 * sections, key takeaways, and optional related quiz question IDs.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class Lesson {

    private String id;
    private String category;
    private String topic;
    private String title;
    private String difficulty;
    private int estimatedMinutes;
    private String introduction;
    private List<LessonSection> sections;
    private List<String> keyTakeaways;
    private List<Integer> relatedQuestionIds;

    /**
     * Creates an empty lesson.
     */
    public Lesson() {
    }

    /**
     * Returns the unique lesson identifier.
     *
     * @return lesson identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique lesson identifier.
     *
     * @param id lesson identifier
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the lesson category.
     *
     * @return lesson category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the lesson category.
     *
     * @param category lesson category
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Returns the lesson topic.
     *
     * @return lesson topic
     */
    public String getTopic() {
        return topic;
    }

    /**
     * Sets the lesson topic.
     *
     * @param topic lesson topic
     */
    public void setTopic(String topic) {
        this.topic = topic;
    }

    /**
     * Returns the lesson title.
     *
     * @return lesson title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the lesson title.
     *
     * @param title lesson title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the lesson difficulty.
     *
     * @return lesson difficulty
     */
    public String getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the lesson difficulty.
     *
     * @param difficulty lesson difficulty
     */
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Returns the estimated reading time in minutes.
     *
     * @return estimated reading time
     */
    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    /**
     * Sets the estimated reading time in minutes.
     *
     * @param estimatedMinutes estimated reading time
     */
    public void setEstimatedMinutes(int estimatedMinutes) {
        this.estimatedMinutes = estimatedMinutes;
    }

    /**
     * Returns the lesson introduction.
     *
     * @return lesson introduction
     */
    public String getIntroduction() {
        return introduction;
    }

    /**
     * Sets the lesson introduction.
     *
     * @param introduction lesson introduction
     */
    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    /**
     * Returns the lesson content sections.
     *
     * @return lesson sections
     */
    public List<LessonSection> getSections() {
        return sections;
    }

    /**
     * Sets the lesson content sections.
     *
     * @param sections lesson sections
     */
    public void setSections(List<LessonSection> sections) {
        this.sections = sections;
    }

    /**
     * Returns the lesson key takeaways.
     *
     * @return key takeaways
     */
    public List<String> getKeyTakeaways() {
        return keyTakeaways;
    }

    /**
     * Sets the lesson key takeaways.
     *
     * @param keyTakeaways key takeaways
     */
    public void setKeyTakeaways(List<String> keyTakeaways) {
        this.keyTakeaways = keyTakeaways;
    }

    /**
     * Returns the IDs of related quiz questions.
     *
     * @return related question IDs
     */
    public List<Integer> getRelatedQuestionIds() {
        return relatedQuestionIds;
    }

    /**
     * Sets the IDs of related quiz questions.
     *
     * @param relatedQuestionIds related question IDs
     */
    public void setRelatedQuestionIds(List<Integer> relatedQuestionIds) {
        this.relatedQuestionIds = relatedQuestionIds;
    }
}
