/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Condiments.java
 * Description: This class represents a simple container for condiment units used
 * in beverages, specifically milk and sugar. It provides read-only access to the
 * amounts of each condiment, supporting clean and organized data handling.
 */
package edu.bu.met.cs665.condiment;

import edu.bu.met.cs665.utilities.Unit;

public class Condiments {
    private final Unit milk;
    private final Unit sugar;

    /**
     * Constructor that initializes condiment units.
     * @param milk The number of milk units.
     * @param sugar The number of sugar units.
     */
    public Condiments(Unit milk, Unit sugar) {
        this.milk = milk;
        this.sugar = sugar;
    }

    /**
     * Returns the stored milk units.
     * @return Unit object representing milk quantity.
     */
    public Unit getMilk() { return milk; }

    /**
     * Returns the stored sugar units.
     * @return Unit object representing sugar quantity.
     */
    public Unit getSugar() { return sugar; }
}


