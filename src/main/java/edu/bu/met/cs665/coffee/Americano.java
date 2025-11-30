/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Americano.java
 * Description: This class represents the Americano beverage in the vending machine.
 * It extends the abstract Coffee class and provides its concrete brewing behavior.
 */

package edu.bu.met.cs665.coffee;

import edu.bu.met.cs665.Coffee;

public class Americano extends Coffee {

    /**
     * Default constructor that initializes the Americano name and price.
     */
    public Americano() {
        super("Americano", 2.00);
    }

    /**
     * Prints a message indicating that Americano is brewing.
     */
    @Override
    public void brew() {
        System.out.println("Americano is brewing...");
    }
}
