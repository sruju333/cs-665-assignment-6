/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: GreenTea.java
 * Description: This class represents the Green Tea beverage type in the vending machine.
 * It extends the abstract Tea class and defines its specific brewing behavior.
 */
package edu.bu.met.cs665.tea;

import edu.bu.met.cs665.Tea;

public class GreenTea extends Tea {

    /**
     * Default constructor that initializes the Green Tea name and price.
     */
    public GreenTea() {
        super("Green Tea", 3.00);
    }

    /**
     * Prints a message indicating that Green Tea is brewing.
     */
    @Override
    public void brew(){
        System.out.println("Green Tea is brewing...");
    }
}
