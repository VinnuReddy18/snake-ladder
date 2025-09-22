package com.snakeladder.model;

/**
 * Represents a player in the Snake and Ladders game.
 * Follows SRP - only manages player-related data and operations.
 */
public class Player {
    private final String name;
    private int position;
    private final int playerId;

    public Player(String name, int playerId) {
        this.name = name;
        this.playerId = playerId;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        if (position < 0) {
            throw new IllegalArgumentException("Position cannot be negative");
        }
        this.position = position;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void move(int steps) {
        this.position += steps;
    }

    public boolean hasWon(int winningPosition) {
        return position >= winningPosition;
    }

    @Override
    public String toString() {
        return String.format("Player{name='%s', position=%d}", name, position);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Player player = (Player) obj;
        return playerId == player.playerId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(playerId);
    }
}
