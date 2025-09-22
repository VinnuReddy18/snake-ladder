package com.snakeladder.service;

import com.snakeladder.model.*;

/**
 * Factory class for creating standard board configurations.
 * Follows SRP - only responsible for board creation.
 * Makes it easy to create different board setups.
 */
public class BoardFactory {

    /**
     * Creates a standard 10x10 Snake and Ladders board with traditional setup.
     * 
     * @return A fully configured Board with snakes and ladders
     */
    public static Board createStandardBoard() {
        Board board = new Board(100);

        // Add standard ladders (bottom -> top)
        board.addSpecialCell(new Ladder(1, 38));
        board.addSpecialCell(new Ladder(4, 14));
        board.addSpecialCell(new Ladder(9, 31));
        board.addSpecialCell(new Ladder(21, 42));
        board.addSpecialCell(new Ladder(28, 84));
        board.addSpecialCell(new Ladder(51, 67));
        board.addSpecialCell(new Ladder(72, 91));
        board.addSpecialCell(new Ladder(80, 99));

        // Add standard snakes (head -> tail)
        board.addSpecialCell(new Snake(17, 7));
        board.addSpecialCell(new Snake(54, 34));
        board.addSpecialCell(new Snake(62, 19));
        board.addSpecialCell(new Snake(64, 60));
        board.addSpecialCell(new Snake(87, 36));
        board.addSpecialCell(new Snake(93, 73));
        board.addSpecialCell(new Snake(95, 75));
        board.addSpecialCell(new Snake(98, 79));

        return board;
    }

    /**
     * Creates a simple board with fewer snakes and ladders for testing.
     * 
     * @return A Board with minimal special cells
     */
    public static Board createSimpleBoard() {
        Board board = new Board(100);

        // Simple setup with just a few snakes and ladders
        board.addSpecialCell(new Ladder(10, 30));
        board.addSpecialCell(new Ladder(50, 70));
        board.addSpecialCell(new Snake(25, 5));
        board.addSpecialCell(new Snake(85, 45));

        return board;
    }

    /**
     * Creates a custom sized board.
     * 
     * @param size The size of the board
     * @return An empty Board of the specified size
     */
    public static Board createCustomBoard(int size) {
        return new Board(size);
    }

    /**
     * Creates a board with custom snakes and ladders.
     * 
     * @param size    Board size
     * @param ladders Array of ladder positions [bottom, top]
     * @param snakes  Array of snake positions [head, tail]
     * @return A configured Board
     */
    public static Board createCustomBoard(int size, int[][] ladders, int[][] snakes) {
        Board board = new Board(size);

        // Add ladders
        if (ladders != null) {
            for (int[] ladder : ladders) {
                if (ladder.length == 2) {
                    board.addSpecialCell(new Ladder(ladder[0], ladder[1]));
                }
            }
        }

        // Add snakes
        if (snakes != null) {
            for (int[] snake : snakes) {
                if (snake.length == 2) {
                    board.addSpecialCell(new Snake(snake[0], snake[1]));
                }
            }
        }

        return board;
    }
}
