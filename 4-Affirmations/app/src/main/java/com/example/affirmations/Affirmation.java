package com.example.affirmations;

public class Affirmation {
    int imageResId;
    String text;

    public Affirmation(int imageResId, String text) {
        this.imageResId = imageResId;
        this.text = text;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getText() {
        return text;
    }
}
