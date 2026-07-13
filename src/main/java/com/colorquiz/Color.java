package com.colorquiz;

public final class Color {
    private final int red;
    private final int green;
    private final int blue;

    public Color(int red, int green, int blue) {
        this.red = clamp(red);
        this.green = clamp(green);
        this.blue = clamp(blue);
    }

    private static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }

    public String toHex() {
        return String.format("#%02X%02X%02X", red, green, blue);
    }

    public String toCssRgb() {
        return "rgb(" + red + ", " + green + ", " + blue + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Color)) {
            return false;
        }
        Color color = (Color) other;
        return red == color.red && green == color.green && blue == color.blue;
    }

    @Override
    public int hashCode() {
        return (red << 16) | (green << 8) | blue;
    }
}
