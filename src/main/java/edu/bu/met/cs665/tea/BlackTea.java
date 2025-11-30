/**
 * Name: SRUJANA NIRRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: BlackTea.java
 * Description: This class represents the Black Tea beverage type in the vending machine.
 * It extends the abstract Tea class and implements the required brewing method.
 */
package edu.bu.met.cs665.tea;

import edu.bu.met.cs665.Tea;

public class BlackTea extends Tea {

    /**
     * Default constructor that initializes the Black Tea name and price.
     */
    public BlackTea() {
        super("Black Tea", 3.00);
    }

    /**
     * Prints a message indicating that Black Tea is brewing.
     */
    @Override
    public void brew() {
        System.out.println("Black Tea is brewing...");
    }
}
