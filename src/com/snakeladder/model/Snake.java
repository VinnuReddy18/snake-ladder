package com.snakeladder.model;

/**
 * Represents a snake on the board.
 * Follows LSP - can be substituted for SpecialCell without issues.
 */
public class Snake extends SpecialCell {

    public Snake(int head, int tail) {
        super(head, tail);
        if (head <= tail) {
            throw new IllegalArgumentException("Snake head must be greater than tail");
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
        return String.format("Snake from %d to %d - Slide down!", start, end);
    }

    public int getHead() {
        return start;
    }

    public int getTail() {
        return end;
    }

    @Override
    public String toString() {
        return String.format("Snake{head=%d, tail=%d}", start, end);
    }
}
