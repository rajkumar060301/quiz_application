package com.crio.xquiz;

import java.util.ArrayList;
import java.util.List;

public class Question {
    private String questionText;
    private List<String> choices;
    private String answer;

    public Question(String questionText, List<String> choices, String answer) {
        if (questionText == null || questionText.trim().isEmpty()) {
            throw new IllegalArgumentException("Question text cannot be null or empty!");
        }
        if (choices == null || choices.isEmpty()) {
            throw new IllegalArgumentException("Choices cannot be null or empty!");
        }

        this.questionText = questionText;
        this.choices = new ArrayList<>(choices); // defensive copy
        this.answer = answer;

        // ✅ ensure answer is always part of choices
        if (answer != null && !this.choices.contains(answer)) {
            this.choices.add(answer);
        }
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getChoices() {
        return new ArrayList<>(choices); // return copy to avoid external mutation
    }

    public String getAnswer() {
        return answer;
    }

    public boolean checkAnswer(String userAnswer) {
        if (userAnswer == null) return false;
        return answer.equalsIgnoreCase(userAnswer.trim());
    }
}
