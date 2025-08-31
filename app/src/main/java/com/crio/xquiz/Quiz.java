package com.crio.xquiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Quiz {
    private String title;
    private List<Question> questions;
    private int score;

    public Quiz(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Quiz title cannot be null or empty!");
        }
        this.title = title;
        this.questions = new ArrayList<>();
        this.score = 0;
    }

    public void addQuestion(Question q) {
        if (q == null) {
            throw new IllegalArgumentException("Question cannot be null!");
        }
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

            if (sc.hasNextInt()) {
                int choice = sc.nextInt();
                if (choice >= 1 && choice <= options.size()) {
                    if (options.get(choice - 1).equalsIgnoreCase(q.getAnswer())) {
                        System.out.println("Correct!");
                        score++;
                    } else {
                        System.out.println("Wrong! Correct answer: " + q.getAnswer());
                    }
                } else {
                    System.out.println("⚠️ Invalid choice! Skipping...");
                }
            } else {
                System.out.println("⚠️ No valid input detected. Skipping question...");
                if (sc.hasNext()) sc.next(); // consume bad token
            }
        }
    }

    public int getFinalScore() {
        return score;
    }

    // ✅ Must match the exact format expected by test
    public void revealAnswerKey() {
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            int num = i + 1;
            System.out.println("Question no. " + num + " : " + q.getQuestionText());
            System.out.println("Answer no. " + num + " : " + q.getAnswer());
        }
    }

    public List<Question> getQuestions() {
        return new ArrayList<>(questions);
    }

    public String getQuizName() {
        return title;
    }
}
