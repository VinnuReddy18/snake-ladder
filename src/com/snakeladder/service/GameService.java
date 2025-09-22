package com.snakeladder.service;

import com.snakeladder.model.*;
import com.snakeladder.util.Dice;
import com.snakeladder.view.GameDisplay;

import java.util.List;
import java.util.ArrayList;

/**
 * Service class that manages the core game logic.
 * Follows SRP - only handles game logic and rules.
 * Follows DIP - depends on abstractions (Dice, GameDisplay) not concrete
 * classes.
 */
public class GameService {
    private final Board board;
    private final List<Player> players;
    private final Dice dice;
    private final GameDisplay display;
    private int currentPlayerIndex;
    private boolean gameFinished;
    private Player winner;

    public GameService(Board board, List<Player> players, Dice dice, GameDisplay display) {
        if (board == null || players == null || dice == null || display == null) {
            throw new IllegalArgumentException("All dependencies must be non-null");
        }
        if (players.isEmpty()) {
            throw new IllegalArgumentException("At least one player is required");
        }

        this.board = board;
        this.players = new ArrayList<>(players);
        this.dice = dice;
        this.display = display;
        this.currentPlayerIndex = 0;
        this.gameFinished = false;
        this.winner = null;
    }

    /**
     * Executes a single turn for the current player.
     * 
     * @return true if the game continues, false if game is finished
     */
    public boolean playTurn() {
        if (gameFinished) {
            return false;
        }

        Player currentPlayer = getCurrentPlayer();
        int diceRoll = dice.roll();

        display.displayDiceRoll(currentPlayer, diceRoll);

        int oldPosition = currentPlayer.getPosition();
        int newPosition = calculateNewPosition(currentPlayer, diceRoll);

        // Check if move is valid (for exact landing rule)
        if (newPosition > board.getSize()) {
            display.displayMessage(String.format(
                    "%s cannot move! Would go beyond position %d (rolled %d from %d)",
                    currentPlayer.getName(), board.getSize(), diceRoll, oldPosition));
            nextPlayer();
            return true;
        }

        currentPlayer.setPosition(newPosition);

        if (newPosition != oldPosition + diceRoll) {
            // Player's position was affected by exact landing rule
            display.displayMessage(String.format(
                    "%s moved to position %d", currentPlayer.getName(), newPosition));
        } else {
            display.displayMessage(String.format(
                    "%s moved from %d to %d", currentPlayer.getName(), oldPosition, newPosition));
        }

        // Process special cells (snakes and ladders)
        processSpecialCells(currentPlayer);

        // Check for winner
        if (checkWinCondition(currentPlayer)) {
            gameFinished = true;
            winner = currentPlayer;
            display.displayWinner(winner);
            return false;
        }

        nextPlayer();
        return true;
    }

    private int calculateNewPosition(Player player, int diceRoll) {
        int currentPosition = player.getPosition();
        int targetPosition = currentPosition + diceRoll;

        // Implement exact landing rule - can't exceed board size
        if (targetPosition > board.getSize()) {
            return currentPosition; // Stay at current position
        }

        return targetPosition;
    }

    private void processSpecialCells(Player player) {
        int currentPosition = player.getPosition();

        if (board.hasSpecialCell(currentPosition)) {
            SpecialCell specialCell = board.getSpecialCell(currentPosition);
            int newPosition = specialCell.processMove(currentPosition);

            if (newPosition != currentPosition) {
                player.setPosition(newPosition);
                display.displaySpecialCellInteraction(
                        player, specialCell.getDescription(), currentPosition, newPosition);
            }
        }
    }

    private boolean checkWinCondition(Player player) {
        return player.getPosition() >= board.getSize();
    }

    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public boolean isGameFinished() {
        return gameFinished;
    }

    public Player getWinner() {
        return winner;
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public Board getBoard() {
        return board;
    }

    public void displayCurrentGameState() {
        display.displayGameState();
        for (Player player : players) {
            display.displayPlayer(player);
        }
    }

    /**
     * Resets the game to initial state.
     */
    public void resetGame() {
        for (Player player : players) {
            player.setPosition(0);
        }
        currentPlayerIndex = 0;
        gameFinished = false;
        winner = null;
    }
}
