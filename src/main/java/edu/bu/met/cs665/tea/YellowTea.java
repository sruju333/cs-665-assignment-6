/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: YellowTea.java
 * Description: This class represents the Yellow Tea beverage type in the vending machine.
 * It extends the abstract Tea class and provides its own implementation of the brew method.
 */

package edu.bu.met.cs665.tea;

import edu.bu.met.cs665.Tea;

public class YellowTea extends Tea {

    /**
     * Default constructor that initializes the Yellow Tea name and price.
     */
    public YellowTea() {
        super("Yellow Tea", 3.00);
    }

    /**
     * Prints a message indicating that Yellow Tea is brewing.
     */
    @Override
    public void brew() {
        System.out.println("Yellow Tea is brewing...");
    }
}
