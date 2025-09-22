package com.snakeladder.view;

import com.snakeladder.model.Player;

/**
 * Console-based implementation of GameDisplay.
 * Follows DIP - implements the GameDisplay abstraction.
 */
public class ConsoleGameDisplay implements GameDisplay {

    @Override
    public void displayGameState() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🎲 SNAKE AND LADDERS GAME 🎲");
        System.out.println("=".repeat(50));
    }

    @Override
    public void displayMessage(String message) {
        System.out.println("📢 " + message);
    }

    @Override
    public void displayPlayer(Player player) {
        System.out.printf("👤 %s is at position %d%n",
                player.getName(), player.getPosition());
    }

    @Override
    public void displayWinner(Player winner) {
        System.out.println("\n" + "🎉".repeat(20));
        System.out.printf("*** CONGRATULATIONS! %s WINS! ***%n", winner.getName());
        System.out.printf("🎯 Final Position: %d%n", winner.getPosition());
        System.out.println("🎉".repeat(20));
    }

    @Override
    public void displayDiceRoll(Player player, int rollValue) {
        String diceEmoji = getDiceEmoji(rollValue);
        System.out.printf("🎲 %s rolled %s (%d)%n",
                player.getName(), diceEmoji, rollValue);
    }

    @Override
    public void displaySpecialCellInteraction(Player player, String description,
            int oldPosition, int newPosition) {
        if (newPosition > oldPosition) {
            // Ladder
            System.out.printf("** %s landed on a LADDER! %s%n",
                    player.getName(), description);
            System.out.printf("   >>> Climbed from position %d to %d%n",
                    oldPosition, newPosition);
        } else if (newPosition < oldPosition) {
            // Snake
            System.out.printf("** %s landed on a SNAKE! %s%n",
                    player.getName(), description);
            System.out.printf("   >>> Slid from position %d to %d%n",
                    oldPosition, newPosition);
        }
    }

    private String getDiceEmoji(int value) {
        return switch (value) {
            case 1 -> "[1]";
            case 2 -> "[2]";
            case 3 -> "[3]";
            case 4 -> "[4]";
            case 5 -> "[5]";
            case 6 -> "[6]";
            default -> "[?]";
        };
    }

    public void displayTurnStart(Player player) {
        System.out.printf("%n🔄 %s's turn (Currently at position %d)%n",
                player.getName(), player.getPosition());
        System.out.print("   Press Enter to roll the dice...");
    }

    public void displayMovement(Player player, int oldPosition, int newPosition) {
        System.out.printf("   🚶 %s moved from %d to %d%n",
                player.getName(), oldPosition, newPosition);
    }

    public void displayGameIntro() {
        System.out.println("\n*** Welcome to Snake and Ladders! ***");
        System.out.println("Rules:");
        System.out.println("   - Roll dice to move forward");
        System.out.println("   - Ladders help you climb up");
        System.out.println("   - Snakes make you slide down");
        System.out.println("   - First to reach position 100 wins!");
        System.out.println("   - You must land exactly on 100 to win");
    }

    public void displayBoardInfo() {
        System.out.println("\nBoard Configuration:");
        System.out.println("Ladders: 1->38, 4->14, 9->31, 21->42, 28->84, 51->67, 72->91, 80->99");
        System.out.println("Snakes: 17->7, 54->34, 62->19, 64->60, 87->36, 93->73, 95->75, 98->79");
    }
}
