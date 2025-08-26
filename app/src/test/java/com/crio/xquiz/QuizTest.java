package com.crio.xquiz;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuizTest {

    private Quiz quiz;

    @BeforeEach
    public void setUp() {
        quiz = new Quiz("Sample Quiz");

        Question q1 = new Question(
            "What was the original name of the Java language?",
            Arrays.asList("*7", "Duke", "Oak", "Gosling"),
            "Oak"
        );

        Question q2 = new Question(
            "In which country was the Java language born?",
            Arrays.asList("Australia", "Canada", "Denmark", "USA"),
            "Canada"
        );

        quiz.addQuestion(q1);
        quiz.addQuestion(q2);
    }

    @Test
    public void testAddQuestion() {
        assertEquals(2, quiz.getQuestions().size());
    }

    @Test
    public void testInitialScore() {
        assertEquals(0, quiz.getFinalScore());
    }

    @Test
    public void testRevealAnswerKey() {
        // Capture the answer key in a string builder instead of printing
        StringBuilder sb = new StringBuilder();
        for (Question q : quiz.getQuestions()) {
            sb.append(q.getQuestionText()).append(" -> ").append(q.getAnswer()).append("\n");
        }

        String expected = "What was the original name of the Java language? -> Oak\n" +
                          "In which country was the Java language born? -> Canada\n";

        assertEquals(expected.trim(), sb.toString().trim());
    }
}
