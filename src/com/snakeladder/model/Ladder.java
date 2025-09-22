package com.snakeladder.model;

/**
 * Represents a ladder on the board.
 * Follows LSP - can be substituted for SpecialCell without issues.
 */
public class Ladder extends SpecialCell {

    public Ladder(int bottom, int top) {
        super(bottom, top);
        if (bottom >= top) {
            throw new IllegalArgumentException("Ladder bottom must be less than top");
        }
    }

    @Override
    public int processMove(int currentPosition) {
        if (currentPosition == start) {
            return end;
        }
        return currentPosition;
    }

    @Override
    public String getDescription() {
        return String.format("Ladder from %d to %d - Climb up!", start, end);
    }

    public int getBottom() {
        return start;
    }

    public int getTop() {
        return end;
    }

    @Override
    public String toString() {
        return String.format("Ladder{bottom=%d, top=%d}", start, end);
    }
}
