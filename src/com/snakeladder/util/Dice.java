package com.snakeladder.util;

/**
 * Interface for dice implementations.
 * Follows ISP - focused interface with only dice-related methods.
 * Follows DIP - abstractions that high-level modules can depend on.
 */
public interface Dice {
    /**
     * Rolls the dice and returns the result.
     * 
     * @return A random number between 1 and the maximum face value
     */
    int roll();

    /**
     * Gets the maximum value this dice can produce.
     * 
     * @return The maximum face value
     */
    int getMaxValue();

    /**
     * Gets the minimum value this dice can produce.
     * 
     * @return The minimum face value (usually 1)
     */
    int getMinValue();
}
