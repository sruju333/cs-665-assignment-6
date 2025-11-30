/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Espresso.java
 * Description: This class represents the Espresso beverage in the vending machine.
 * It extends the abstract Coffee class and implements its own brewing process.
 */
package edu.bu.met.cs665.coffee;

import edu.bu.met.cs665.Coffee;

public class Espresso extends Coffee {

    /**
     * Default constructor that initializes the Espresso name and price.
     */
    public Espresso() {
        super("Espresso", 2.00);
    }

    /**
     * Prints a message indicating that Espresso is brewing.
     */
    @Override
    public void brew() {
        System.out.println("Espresso is brewing...");
    }
}
