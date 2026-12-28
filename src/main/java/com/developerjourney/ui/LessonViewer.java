
package com.developerjourney.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.developerjourney.model.Lesson;
import com.developerjourney.model.LessonSection;

/**
 * Displays learning lessons in navigable pages.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LessonViewer {

    private static final int PAGE_SIZE = 23;
    private static final int LINE_WIDTH = 150;

    private final Scanner scanner;

    /**
     * Creates a lesson viewer.
     *
     * @param scanner shared console input scanner
     */
    public LessonViewer(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Displays a lesson with next, previous, and restart navigation.
     *
     * @param lesson lesson to display
     */
    public void display(Lesson lesson) {

        List<List<String>> pages = buildPages(lesson);

        int currentPage = 0;
        boolean viewing = true;

        while (viewing) {

            displayPage(lesson, pages, currentPage);

            System.out.println();

            String nextOption = currentPage < pages.size() - 1
                    ? "[Enter/N] Next | "
                    : "";

            System.out.print(
                    nextOption
                            + "[B] Previous | "
                            + "[R] Restart | "
                            + "[Q] Return: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty() || input.equalsIgnoreCase("N")) {

                if (currentPage < pages.size() - 1) {
                    currentPage++;
                } else {
                    System.out.println("You are already on the last page.");
                }

            } else if (input.equalsIgnoreCase("B")) {

                if (currentPage > 0) {
                    currentPage--;
                } else {
                    System.out.println("You are already on the first page.");
                }

            } else if (input.equalsIgnoreCase("R")) {

                currentPage = 0;

            } else if (input.equalsIgnoreCase("Q")) {

                viewing = false;

            } else {

                System.out.println("Invalid selection. Please try again.");
            }
        }
    }

    /**
     * Displays an individual lesson page.
     *
     * @param lesson    lesson being displayed
     * @param pages     all pages belonging to the lesson
     * @param pageIndex zero-based page index
     */
    private void displayPage(
            Lesson lesson,
            List<List<String>> pages,
            int pageIndex) {

        System.out.println();

        if (pageIndex == 0) {

            System.out.println("==================================================");
            System.out.println(lesson.getTitle());
            System.out.println("==================================================");

            System.out.println("Category: " + lesson.getCategory());
            System.out.println("Topic: " + lesson.getTopic());
            System.out.println("Difficulty: " + lesson.getDifficulty());
            System.out.println();
        } else {

            System.out.println(lesson.getTitle());
            System.out.println();
        }

        System.out.println(
                "PAGE " + (pageIndex + 1) + " OF " + pages.size());

        System.out.println();

        for (String line : pages.get(pageIndex)) {
            System.out.println(line);
        }
    }

    /**
     * Builds lesson pages from the introduction, sections, and takeaways.
     *
     * @param lesson lesson to paginate
     * @return list of pages containing formatted lesson lines
     */
    private List<List<String>> buildPages(Lesson lesson) {

        List<List<String>> pages = new ArrayList<>();

        List<String> currentPage = new ArrayList<>();
        List<String> blocks = new ArrayList<>();

        blocks.addAll(wrapText(lesson.getIntroduction()));

        String pendingHeading = null;

        for (LessonSection section : lesson.getSections()) {

            if ("HEADING".equalsIgnoreCase(section.getType())) {
                pendingHeading = section.getContent();
                continue;
            }

            List<String> sectionLines = formatSection(section);

            if (pendingHeading != null) {

                List<String> combined = new ArrayList<>();

                combined.add("");
                combined.add(pendingHeading);
                combined.addAll(sectionLines);

                blocks.addAll(combined);

                pendingHeading = null;

            } else {
                blocks.addAll(sectionLines);
            }
        }

        if (pendingHeading != null) {
            blocks.add("");
            blocks.add(pendingHeading);
            blocks.add("------------------------------------------");
        }

        List<String> takeawayLines = new ArrayList<>();

        takeawayLines.add("");
        takeawayLines.add("KEY TAKEAWAYS");
        takeawayLines.add("--------------------------------------------------");

        for (String takeaway : lesson.getKeyTakeaways()) {
            takeawayLines.addAll(wrapText("- " + takeaway));
        }

        blocks.addAll(takeawayLines);

        for (String line : blocks) {

            if (!currentPage.isEmpty()
                    && currentPage.size() >= PAGE_SIZE) {

                pages.add(currentPage);
                currentPage = new ArrayList<>();
            }

            currentPage.add(line);
        }

        if (!currentPage.isEmpty()) {
            pages.add(currentPage);
        }

        if (pages.isEmpty()) {
            pages.add(new ArrayList<>());
        }

        return pages;
    }

    /**
     * Formats a lesson section into displayable console lines.
     *
     * @param section section to format
     * @return formatted section lines
     */
    private List<String> formatSection(LessonSection section) {

        List<String> lines = new ArrayList<>();

        String type = section.getType().toUpperCase();

        switch (type) {

            case "PARAGRAPH":
                lines.addAll(wrapText(section.getContent()));
                break;

            case "CODE":
                lines.add("Code Example (" + section.getLanguage() + "):");

                for (String codeLine : section.getContent().split("\\R", -1)) {
                    lines.add(codeLine);
                }

                break;

            case "NOTE":
                lines.add("[NOTE]");
                lines.addAll(wrapText(section.getContent()));
                break;

            default:
                lines.add(
                        "Unsupported lesson section type: "
                                + section.getType());
                break;
        }

        return lines;
    }

    /**
     * Wraps text to fit within the configured console width.
     *
     * @param content text to wrap
     * @return wrapped text lines
     */
    private List<String> wrapText(String content) {

        List<String> lines = new ArrayList<>();

        if (content == null || content.isEmpty()) {
            lines.add("");
            return lines;
        }

        String[] paragraphs = content.split("\\R", -1);

        for (String paragraph : paragraphs) {

            if (paragraph.isBlank()) {
                lines.add("");
                continue;
            }

            StringBuilder currentLine = new StringBuilder();

            for (String word : paragraph.trim().split("\\s+")) {

                if (currentLine.length() == 0) {

                    currentLine.append(word);

                } else if (currentLine.length()
                        + word.length() + 1 <= LINE_WIDTH) {

                    currentLine.append(" ").append(word);

                } else {

                    lines.add(currentLine.toString());
                    currentLine = new StringBuilder(word);
                }
            }

            if (currentLine.length() > 0) {
                lines.add(currentLine.toString());
            }
        }

        return lines;
    }
}
