package com.bridgelabz.oopsbannerapp;

public class CharacterPattern {

    private char character;
    private String[] pattern;

    // Constructor
    public CharacterPattern(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    // Getter
    public char getCharacter() {
        return character;
    }

    public String[] getPattern() {
        return pattern;
    }
}