package com.snakeladder.view;

import com.snakeladder.model.Player;

/**
 * Interface for game display operations.
 * Follows ISP - focused interface for display-related methods only.
 */
public interface GameDisplay {
    /**
     * Displays the current state of the game.
     */
    void displayGameState();

    /**
     * Displays a message to the user.
     * 
     * @param message The message to display
     */
    void displayMessage(String message);

    /**
     * Displays player information.
     * 
     * @param player The player to display
     */
    void displayPlayer(Player player);

    /**
     * Displays the winner of the game.
     * 
     * @param winner The winning player
     */
    void displayWinner(Player winner);

    /**
     * Displays dice roll result.
     * 
     * @param player    The player who rolled
     * @param rollValue The value rolled
     */
    void displayDiceRoll(Player player, int rollValue);

    /**
     * Displays special cell interaction.
     * 
     * @param player      The player involved
     * @param description Description of the special cell
     * @param oldPosition Previous position
     * @param newPosition New position after special cell processing
     */
    void displaySpecialCellInteraction(Player player, String description,
            int oldPosition, int newPosition);
}
