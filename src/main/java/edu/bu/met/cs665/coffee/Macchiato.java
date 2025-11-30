/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Macchiato.java
 * Description: This class represents the Macchiato beverage in the vending machine.
 * It extends the abstract Coffee class and implements its specific brewing behavior.
 */
package edu.bu.met.cs665.coffee;

import edu.bu.met.cs665.Coffee;

public class Macchiato extends Coffee {

    /**
     * Default constructor that initializes the Macchiato name and price.
     */
    public Macchiato() {
        super("Macchiato", 2.00);
    }

    /**
     * Prints a message indicating that Macchiato is brewing.
     */
    @Override
    public void brew() {
        System.out.println("Macchiato is brewing...");
    }
}
