
package com.developerjourney.model;

/**
 * Represents an individual section within a learning lesson.
 *
 * Supported section types include HEADING, PARAGRAPH, CODE, and NOTE.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LessonSection {

    private String type;
    private String language;
    private String content;

    /**
     * Creates an empty lesson section.
     */
    public LessonSection() {
    }

    /**
     * Returns the section type.
     *
     * @return section type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the section type.
     *
     * @param type section type
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Returns the programming language associated with the section.
     *
     * @return programming language, or null if not applicable
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Sets the programming language associated with the section.
     *
     * @param language programming language
     */
    public void setLanguage(String language) {
        this.language = language;
    }

    /**
     * Returns the section content.
     *
     * @return section content
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the section content.
     *
     * @param content section content
     */
    public void setContent(String content) {
        this.content = content;
    }
}
