package com.crio.xquiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Quiz {
    private String title;
    private List<Question> questions;
    private int score;

    public Quiz(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
        this.score = 0;
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public void attemptQuiz() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to: " + title);

        for (Question q : questions) {
            System.out.println("\n" + q.getQuestionText());
            List<String> options = q.getChoices();

            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }

            System.out.print("Enter your choice (1-" + options.size() + "): ");
            int choice = sc.nextInt();

            if (options.get(choice - 1).equalsIgnoreCase(q.getAnswer())) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + q.getAnswer());
            }
        }
    }

    public int getFinalScore() {
        return score;
    }

    public void revealAnswerKey() {
        for (Question q : questions) {
            System.out.println(q.getQuestionText() + " -> " + q.getAnswer());
        }
    }

    public List<Question> getQuestions() {
        return questions;
    }

    // ✅ Added method for test cases
    public String getQuizName() {
        return title;
    }
}
