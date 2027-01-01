
package com.developerjourney.ui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.terminal.MouseEvent;
import com.developerjourney.model.Lesson;
import com.developerjourney.model.LessonSection;

/**
 * Displays learning lessons with interactive keyboard navigation.
 *
 * @author Developer Journey
 * @version 1.0
 */
public class LessonViewer {

    private static final int PAGE_SIZE = 23;
    private static final int SCROLL_INCREMENT = 5;
    private static final int LINE_WIDTH = 150;
    private static final int LINE_INCREMENT = 1;
    private static final int ESCAPE_KEY = 27;

    /**
     * Creates a lesson viewer.
     */
    public LessonViewer() {
    }

    /**
     * Displays a lesson with keyboard and mouse-wheel navigation.
     *
     * @param lesson lesson to display
     */
    public void display(Lesson lesson) {

        List<String> lines = buildLines(lesson);

        int scrollPosition = 0;
        boolean viewing = true;

        try (Terminal terminal = TerminalBuilder.builder()
                .system(true)
                .build()) {

            terminal.enterRawMode();

            boolean mouseEnabled = terminal.hasMouseSupport()
                    && terminal.trackMouse(Terminal.MouseTracking.Normal);

            try {

                while (viewing) {

                    displayContent(lesson, lines, scrollPosition);

                    System.out.println();

                    System.out.print(
                            "[Mouse Wheel] Scroll | [Space] Scroll 5 lines | "
                                    + "[N/Enter] Next | [B] Previous | "
                                    + "[R] Restart | [Q] Return");

                    if (!mouseEnabled) {
                        System.out.print(" | Mouse unavailable");
                    }

                    System.out.flush();

                    int key = terminal.reader().read();

                    if (key == -1) {
                        viewing = false;
                        continue;
                    }

                    // Detect mouse-wheel events.
                    if (key == 27) {

                        int secondKey = terminal.reader().read();
                        int thirdKey = terminal.reader().read();

                        if (secondKey == '['
                                && (thirdKey == '<' || thirdKey == 'M')) {

                            String prefix = thirdKey == '<'
                                    ? "\033[<"
                                    : "\033[M";

                            MouseEvent event = terminal.readMouseEvent(prefix);

                            if (event.getType() == MouseEvent.Type.Wheel) {

                                if (event.getButton() == MouseEvent.Button.WheelUp) {

                                    scrollPosition = Math.max(
                                            0,
                                            scrollPosition - LINE_INCREMENT);

                                } else if (event.getButton() == MouseEvent.Button.WheelDown) {

                                    scrollPosition = Math.min(
                                            scrollPosition + LINE_INCREMENT,
                                            Math.max(0, lines.size() - PAGE_SIZE));
                                }
                            }
                        }

                        continue;
                    }

                    switch (Character.toLowerCase((char) key)) {

                        case ' ':
                            scrollPosition = Math.min(
                                    scrollPosition + SCROLL_INCREMENT,
                                    Math.max(0, lines.size() - PAGE_SIZE));
                            break;

                        case 'n':
                        case '\r':
                        case '\n':
                            scrollPosition = Math.min(
                                    scrollPosition + PAGE_SIZE,
                                    Math.max(0, lines.size() - PAGE_SIZE));
                            break;

                        case 'b':
                            scrollPosition = Math.max(
                                    0, scrollPosition - PAGE_SIZE);
                            break;

                        case 'r':
                            scrollPosition = 0;
                            break;

                        case 'q':
                            viewing = false;
                            break;

                        default:
                            break;
                    }
                }

            } finally {

                // Restore normal terminal mouse behavior.
                if (mouseEnabled) {
                    terminal.trackMouse(Terminal.MouseTracking.Off);
                }

                terminal.flush();
            }

        } catch (IOException exception) {

            System.out.println();
            System.out.println(
                    "Unable to read keyboard input: "
                            + exception.getMessage());
        }
    }

    /**
     * Displays the visible portion of a lesson.
     *
     * @param lesson         lesson being displayed
     * @param lines          all formatted lesson lines
     * @param scrollPosition first visible line
     */
    private void displayContent(
            Lesson lesson,
            List<String> lines,
            int scrollPosition) {

        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("==================================================");
        System.out.println(lesson.getTitle());
        System.out.println("==================================================");
        System.out.println("Category: " + lesson.getCategory());
        System.out.println("Topic: " + lesson.getTopic());
        System.out.println("Difficulty: " + lesson.getDifficulty());
        System.out.println();

        int endPosition = Math.min(
                scrollPosition + PAGE_SIZE, lines.size());

        for (int i = scrollPosition; i < endPosition; i++) {
            System.out.println(lines.get(i));
        }

        System.out.println();
        System.out.println(
                "Lines " + (scrollPosition + 1)
                        + "-" + endPosition
                        + " of " + lines.size());
    }

    /**
     * Builds the complete lesson content as formatted lines.
     *
     * @param lesson lesson to format
     * @return formatted lesson lines
     */
    private List<String> buildLines(Lesson lesson) {

        List<String> lines = new ArrayList<>();

        lines.addAll(wrapText(lesson.getIntroduction()));

        String pendingHeading = null;

        for (LessonSection section : lesson.getSections()) {

            if ("HEADING".equalsIgnoreCase(section.getType())) {
                pendingHeading = section.getContent();
                continue;
            }

            List<String> sectionLines = formatSection(section);

            if (pendingHeading != null) {
                lines.add("");
                lines.add(pendingHeading);
                lines.addAll(sectionLines);
                pendingHeading = null;
            } else {
                lines.addAll(sectionLines);
            }
        }

        if (pendingHeading != null) {
            lines.add("");
            lines.add(pendingHeading);
            lines.add("------------------------------------------");
        }

        lines.add("");
        lines.add("KEY TAKEAWAYS");
        lines.add("--------------------------------------------------");

        for (String takeaway : lesson.getKeyTakeaways()) {
            lines.addAll(wrapText("- " + takeaway));
        }

        return lines;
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
                lines.add("Code Example (" + section.getLanguage() + "):\n");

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
