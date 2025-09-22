package com.snakeladder.controller;

import com.snakeladder.model.*;
import com.snakeladder.service.*;
import com.snakeladder.util.*;
import com.snakeladder.view.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main controller class that manages the game flow.
 * Follows SRP - only handles game flow control and user interaction.
 * Follows DIP - depends on abstractions, not concrete implementations.
 */
public class GameController {
    private GameService gameService;
    private final Scanner scanner;
    private final ConsoleGameDisplay display;

    public GameController() {
        this.scanner = new Scanner(System.in);
        this.display = new ConsoleGameDisplay();
    }

    /**
     * Starts and manages the complete game session.
     */
    public void startGame() {
        display.displayGameIntro();

        // Setup game
        List<Player> players = setupPlayers();
        Board board = BoardFactory.createStandardBoard();
        Dice dice = new StandardDice();

        gameService = new GameService(board, players, dice, display);

        display.displayBoardInfo();
        display.displayMessage("Game setup complete! Let's start playing.");

        // Main game loop
        playGameLoop();

        // Ask for replay
        askForReplay();
    }

    private List<Player> setupPlayers() {
        List<Player> players = new ArrayList<>();

        System.out.print("\n👥 Enter number of players (2-6): ");
        int numPlayers = getValidPlayerCount();

        for (int i = 1; i <= numPlayers; i++) {
            System.out.printf("Enter name for Player %d: ", i);
            String name = scanner.nextLine().trim();

            // Ensure non-empty name
            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Please enter a valid name: ");
                name = scanner.nextLine().trim();
            }

            players.add(new Player(name, i));
        }

        System.out.println("\n✅ Players registered:");
        for (Player player : players) {
            System.out.println("   👤 " + player.getName());
        }

        return players;
    }

    private int getValidPlayerCount() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int count = Integer.parseInt(input);

                if (count >= 2 && count <= 6) {
                    return count;
                } else {
                    System.out.print("Please enter a number between 2 and 6: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number between 2 and 6: ");
            }
        }
    }

    private void playGameLoop() {
        while (!gameService.isGameFinished()) {
            Player currentPlayer = gameService.getCurrentPlayer();

            // Display current turn
            display.displayTurnStart(currentPlayer);

            // Wait for user input
            waitForEnter();

            // Play the turn
            boolean continueGame = gameService.playTurn();

            if (!continueGame) {
                break;
            }

            // Small pause for readability
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void waitForEnter() {
        scanner.nextLine();
    }

    private void askForReplay() {
        System.out.print("\n🔄 Would you like to play again? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("y") || response.equals("yes")) {
            gameService.resetGame();
            display.displayMessage("🎮 Starting new game!");
            playGameLoop();
            askForReplay();
        } else {
            display.displayMessage("👋 Thank you for playing Snake and Ladders!");
        }
    }

    /**
     * Displays the current state of all players.
     */
    public void displayGameStatus() {
        if (gameService != null) {
            gameService.displayCurrentGameState();
        }
    }

    /**
     * For testing purposes - allows injection of dependencies.
     */
    public GameController(GameService gameService, Scanner scanner) {
        this.gameService = gameService;
        this.scanner = scanner;
        this.display = new ConsoleGameDisplay();
    }
}
