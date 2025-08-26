package com.crio.xquiz;

import java.util.List;

public class Question {
    private String questionText;
    private List<String> choices;
    private String answer;

    public Question(String questionText, List<String> choices, String answer) {
        this.questionText = questionText;
        this.choices = choices;
        this.answer = answer;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getChoices() {
        return choices;
    }

    public String getAnswer() {
        return answer;
    }

    // ✅ Added method for test cases
    public boolean checkAnswer(String userAnswer) {
        if (userAnswer == null) return false;
        return answer.equalsIgnoreCase(userAnswer.trim());
    }
}
