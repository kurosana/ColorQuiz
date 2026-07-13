package com.colorquiz;

import java.util.List;

public final class ColorQuizGame {
    private final ColorGenerator generator = new ColorGenerator();

    private Color currentColor;
    private List<String> choices;
    private int score;
    private int totalQuestions;
    private int correctAnswers;
    private boolean answered;

    public void startNewRound() {
        currentColor = generator.randomColor();
        choices = generator.createChoices(currentColor);
        totalQuestions++;
        answered = false;
    }

    public Color getCurrentColor() {
        return currentColor;
    }

    public List<String> getChoices() {
        return choices;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public boolean isAnswered() {
        return answered;
    }

    public boolean answer(String selectedHex) {
        if (answered || currentColor == null) {
            return false;
        }

        answered = true;
        boolean correct = currentColor.toHex().equalsIgnoreCase(selectedHex);
        if (correct) {
            score += 10;
            correctAnswers++;
        }
        return correct;
    }

    public String getCorrectHex() {
        return currentColor != null ? currentColor.toHex() : "";
    }
}
