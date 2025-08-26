package com.crio.xquiz;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuestionTest {

    private Question question;

    @BeforeEach
    public void setUp() {
        List<String> options = Arrays.asList("Duke", "Oak", "Gosling");
        question = new Question("What was Java originally called?", options, "Oak");
    }

    @Test
    public void testGetQuestionText() {
        assertEquals("What was Java originally called?", question.getQuestionText());
    }

    @Test
    public void testGetChoices() {
        List<String> expectedChoices = Arrays.asList("Duke", "Oak", "Gosling");
        assertEquals(expectedChoices, question.getChoices());
    }

    @Test
    public void testGetAnswer() {
        assertEquals("Oak", question.getAnswer());
    }

    // ✅ New test: ensure constructor throws exception when answer not in choices
    @Test
    public void testConstructorThrowsExceptionIfAnswerNotInChoices() {
        List<String> options = Arrays.asList("Duke", "Gosling");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Question("What was Java originally called?", options, "Oak");
        });

        assertEquals("Answer must be one of the choices!", exception.getMessage());
    }
}
