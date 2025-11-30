/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Unit.java
 * Description: Represents a unit measurement for condiments such as milk or sugar.
 * Ensures the unit value is always non-negative and provides a simple immutable
 * structure for handling quantities.
 */
package edu.bu.met.cs665.utilities;

public class Unit {
    private final Integer value;

    /**
     * Constructor that initializes the unit value.
     * @param value The numeric value of the unit.
     * @throws IllegalArgumentException If value is null or negative.
     */
    public Unit(Integer value) {
        if (value == null || value < 0)
            throw new IllegalArgumentException("Unit value cannot be null or negative");
        this.value = value;
    }

    /**
     * Returns the unit's integer value.
     * @return Unit value.
     */
    public Integer getValue() {
        return value;
    }
}

