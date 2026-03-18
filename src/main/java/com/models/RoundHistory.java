package com.models;

public class RoundHistory {
    private String text;


    public RoundHistory(int roundNumber) {
        text = "\n\n--- Tour " + roundNumber + " ---";
    }

    public void addHistory(String history) {
        text += "\n" + history;
    }

    @Override
    public String toString() {
        return text;
    }
}