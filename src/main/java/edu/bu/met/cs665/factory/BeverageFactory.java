/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: BeverageFactory.java
 * Description: This class implements a simple factory responsible for creating beverage
 * objects based on a given string input. It centralizes the object creation logic for
 * all Tea and Coffee subclasses, allowing the vending machine to request beverages
 * without directly instantiating specific types. This promotes cleaner code and reduces
 * coupling between components.
 */
package edu.bu.met.cs665.factory;

import edu.bu.met.cs665.*;
import edu.bu.met.cs665.coffee.Americano;
import edu.bu.met.cs665.coffee.Espresso;
import edu.bu.met.cs665.coffee.Latte;
import edu.bu.met.cs665.coffee.Macchiato;
import edu.bu.met.cs665.tea.BlackTea;
import edu.bu.met.cs665.tea.GreenTea;
import edu.bu.met.cs665.tea.YellowTea;

public class BeverageFactory {


    /**
     * Private constructor to prevent instantiation of this utility class.
     * Ensures that the factory can only be used through its static methods.
     */
    private BeverageFactory() {
        // Explicit private constructor
    }

    /**
     * Creates and returns a beverage object based on the provided name.
     *
     * @param beverage The beverage name as entered by the user.
     * @return A Beverage object corresponding to the given name,
     *         or null if no matching beverage is found.
     */
    public static Beverage create(String beverage) {
        switch (beverage.toLowerCase()) {
            case "espresso": return new Espresso();
            case "americano": return new Americano();
            case "latte": return new Latte();
            case "macchiato": return new Macchiato();
            case "black tea": return new BlackTea();
            case "green tea": return new GreenTea();
            case "yellow tea": return new YellowTea();
            default: return null;
        }
    }
}
