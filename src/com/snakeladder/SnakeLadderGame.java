package com.snakeladder;

import com.snakeladder.controller.GameController;

/**
 * Main class to run the Snake and Ladders game.
 * Entry point for the application.
 */
public class SnakeLadderGame {

    public static void main(String[] args) {
        try {
            GameController controller = new GameController();
            controller.startGame();
        } catch (Exception e) {
            System.err.println("ERROR: An error occurred while running the game: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
