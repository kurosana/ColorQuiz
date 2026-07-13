package com.colorquiz;

import org.teavm.jso.browser.Window;
import org.teavm.jso.dom.css.CSSStyleDeclaration;
import org.teavm.jso.dom.events.EventListener;
import org.teavm.jso.dom.html.HTMLButtonElement;
import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

public final class Main {
    private final ColorQuizGame game = new ColorQuizGame();
    private HTMLElement colorBox;
    private HTMLElement scoreText;
    private HTMLElement feedbackText;
    private HTMLButtonElement nextButton;
    private HTMLElement choicesContainer;
    private HTMLButtonElement[] choiceButtons = new HTMLButtonElement[4];

    public static void main(String[] args) {
        new Main().start();
    }

    private void start() {
        HTMLDocument document = Window.current().getDocument();
        HTMLElement body = document.getBody();
        body.getClassList().add("app-body");

        HTMLElement app = document.createElement("div");
        app.getClassList().add("app");
        body.appendChild(app);

        HTMLElement title = document.createElement("h1");
        title.setTextContent("カラーコードクイズ");
        app.appendChild(title);

        HTMLElement description = document.createElement("p");
        description.getClassList().add("description");
        description.setTextContent("表示された色の正しいカラーコード（#RRGGBB）を選んでください。");
        app.appendChild(description);

        scoreText = document.createElement("p");
        scoreText.getClassList().add("score");
        app.appendChild(scoreText);

        colorBox = document.createElement("div");
        colorBox.getClassList().add("color-box");
        app.appendChild(colorBox);

        choicesContainer = document.createElement("div");
        choicesContainer.getClassList().add("choices");
        app.appendChild(choicesContainer);

        for (int i = 0; i < 4; i++) {
            final int index = i;
            HTMLButtonElement button = (HTMLButtonElement) document.createElement("button");
            button.getClassList().add("choice-button");
            button.addEventListener("click", new EventListener<org.teavm.jso.dom.events.Event>() {
                @Override
                public void handleEvent(org.teavm.jso.dom.events.Event event) {
                    handleChoice(index);
                }
            });
            choiceButtons[i] = button;
            choicesContainer.appendChild(button);
        }

        feedbackText = document.createElement("p");
        feedbackText.getClassList().add("feedback");
        app.appendChild(feedbackText);

        nextButton = (HTMLButtonElement) document.createElement("button");
        nextButton.getClassList().add("next-button");
        nextButton.setTextContent("次の問題");
        nextButton.addEventListener("click", new EventListener<org.teavm.jso.dom.events.Event>() {
            @Override
            public void handleEvent(org.teavm.jso.dom.events.Event event) {
                startRound();
            }
        });
        nextButton.setDisabled(true);
        app.appendChild(nextButton);

        HTMLElement footer = document.createElement("p");
        footer.getClassList().add("footer");
        footer.setTextContent("Powered by Java + TeaVM");
        app.appendChild(footer);

        startRound();
    }

    private void startRound() {
        game.startNewRound();
        updateScore();
        feedbackText.setTextContent("");
        feedbackText.getClassList().remove("correct", "incorrect");
        nextButton.setDisabled(true);

        Color color = game.getCurrentColor();
        CSSStyleDeclaration style = colorBox.getStyle();
        style.setProperty("background-color", color.toCssRgb());

        for (int i = 0; i < choiceButtons.length; i++) {
            HTMLButtonElement button = choiceButtons[i];
            button.setTextContent(game.getChoices().get(i));
            button.setDisabled(false);
            button.getClassList().remove("correct-choice", "wrong-choice");
        }
    }

    private void handleChoice(int index) {
        if (game.isAnswered()) {
            return;
        }

        String selected = game.getChoices().get(index);
        boolean correct = game.answer(selected);
        String correctHex = game.getCorrectHex();

        for (int i = 0; i < choiceButtons.length; i++) {
            HTMLButtonElement button = choiceButtons[i];
            button.setDisabled(true);
            String choice = game.getChoices().get(i);
            if (choice.equalsIgnoreCase(correctHex)) {
                button.getClassList().add("correct-choice");
            } else if (i == index && !correct) {
                button.getClassList().add("wrong-choice");
            }
        }

        if (correct) {
            feedbackText.setTextContent("正解！ +10点");
            feedbackText.getClassList().add("correct");
            feedbackText.getClassList().remove("incorrect");
        } else {
            feedbackText.setTextContent("不正解。正解は " + correctHex + " でした。");
            feedbackText.getClassList().add("incorrect");
            feedbackText.getClassList().remove("correct");
        }

        updateScore();
        nextButton.setDisabled(false);
    }

    private void updateScore() {
        if (game.getTotalQuestions() == 0) {
            scoreText.setTextContent("スコア: 0点");
            return;
        }

        int accuracy = (game.getCorrectAnswers() * 100) / game.getTotalQuestions();
        scoreText.setTextContent(
                "スコア: " + game.getScore() + "点  |  "
                        + "正解: " + game.getCorrectAnswers() + "/" + game.getTotalQuestions()
                        + "  |  正答率: " + accuracy + "%"
        );
    }
}
