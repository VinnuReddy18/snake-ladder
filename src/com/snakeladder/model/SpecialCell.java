package com.snakeladder.model;

/**
 * Abstract base class for special cells on the board (Snake and Ladder).
 * Follows OCP - open for extension, closed for modification.
 */
public abstract class SpecialCell {
    protected final int start;
    protected final int end;

    public SpecialCell(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    /**
     * Template method defining the behavior when a player lands on this cell.
     * Subclasses implement the specific behavior.
     */
    public abstract int processMove(int currentPosition);

    /**
     * Returns a description of what happens when landing on this cell.
     */
    public abstract String getDescription();

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        SpecialCell that = (SpecialCell) obj;
        return start == that.start && end == that.end;
    }

    @Override
    public int hashCode() {
        return start * 31 + end;
    }
}
