/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Latte.java
 * Description: This class represents the Latte beverage in the vending machine.
 * It extends the abstract Coffee class and provides its specific brewing implementation.
 */
package edu.bu.met.cs665.coffee;

import edu.bu.met.cs665.Coffee;

public class Latte extends Coffee {

    /**
     * Default constructor that initializes the Latte name and price.
     */
    public Latte() {
        super("Latte", 2.00);
    }


    /**
     * Prints a message indicating that Latte is brewing.
     */
    @Override
    public void brew() {
        System.out.println("Latte is brewing...");
    }
}
