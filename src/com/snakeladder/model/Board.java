package com.snakeladder.model;

import java.util.*;

/**
 * Represents the game board with snakes and ladders.
 * Follows SRP - only manages board-related operations.
 */
public class Board {
    private final int size;
    private final Map<Integer, SpecialCell> specialCells;

    public Board(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Board size must be positive");
        }
        this.size = size;
        this.specialCells = new HashMap<>();
    }

    public void addSpecialCell(SpecialCell cell) {
        if (cell.getStart() < 1 || cell.getStart() > size ||
                cell.getEnd() < 1 || cell.getEnd() > size) {
            throw new IllegalArgumentException("Special cell positions must be within board bounds");
        }
        specialCells.put(cell.getStart(), cell);
    }

    public int processPosition(int position) {
        SpecialCell cell = specialCells.get(position);
        if (cell != null) {
            return cell.processMove(position);
        }
        return position;
    }

    public SpecialCell getSpecialCell(int position) {
        return specialCells.get(position);
    }

    public boolean hasSpecialCell(int position) {
        return specialCells.containsKey(position);
    }

    public int getSize() {
        return size;
    }

    public boolean isValidPosition(int position) {
        return position >= 1 && position <= size;
    }

    public List<SpecialCell> getAllSpecialCells() {
        return new ArrayList<>(specialCells.values());
    }

    public Map<Integer, SpecialCell> getSpecialCellsMap() {
        return new HashMap<>(specialCells);
    }

    @Override
    public String toString() {
        return String.format("Board{size=%d, specialCells=%d}", size, specialCells.size());
    }
}
