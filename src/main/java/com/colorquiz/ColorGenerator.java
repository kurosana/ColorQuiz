package com.colorquiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public final class ColorGenerator {
    private final Random random = new Random();

    public Color randomColor() {
        return new Color(
                random.nextInt(256),
                random.nextInt(256),
                random.nextInt(256)
        );
    }

    public List<String> createChoices(Color correct) {
        List<String> choices = new ArrayList<>();
        choices.add(correct.toHex());

        while (choices.size() < 4) {
            Color candidate = createDistractor(correct);
            String hex = candidate.toHex();
            if (!choices.contains(hex)) {
                choices.add(hex);
            }
        }

        Collections.shuffle(choices, random);
        return choices;
    }

    private Color createDistractor(Color correct) {
        int channel = random.nextInt(3);
        int delta = random.nextBoolean() ? random.nextInt(40) + 10 : -(random.nextInt(40) + 10);

        int red = correct.getRed();
        int green = correct.getGreen();
        int blue = correct.getBlue();

        switch (channel) {
            case 0:
                red += delta;
                break;
            case 1:
                green += delta;
                break;
            default:
                blue += delta;
                break;
        }

        return new Color(red, green, blue);
    }
}
