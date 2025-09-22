package com.snakeladder.util;

import java.util.Random;

/**
 * Standard six-sided dice implementation.
 * Follows DIP - implements the Dice abstraction.
 */
public class StandardDice implements Dice {
    private final Random random;
    private final int minValue;
    private final int maxValue;

    public StandardDice() {
        this(new Random(), 1, 6);
    }

    public StandardDice(Random random, int minValue, int maxValue) {
        if (minValue >= maxValue) {
            throw new IllegalArgumentException("Min value must be less than max value");
        }
        this.random = random;
        this.minValue = minValue;
        this.maxValue = maxValue;
    }

    @Override
    public int roll() {
        return random.nextInt(maxValue - minValue + 1) + minValue;
    }

    @Override
    public int getMaxValue() {
        return maxValue;
    }

    @Override
    public int getMinValue() {
        return minValue;
    }

    @Override
    public String toString() {
        return String.format("StandardDice{min=%d, max=%d}", minValue, maxValue);
    }
}
