/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Coffee.java
 * Description: This abstract class represents the base structure for all coffee beverages
 * in the vending machine. It inherits from the Beverage class and provides a framework
 * for concrete coffee types to implement their brewing process.
 */
package edu.bu.met.cs665;

public abstract class Coffee extends Beverage {

    /**
     * Constructor that initializes the name and base price of the coffee.
     * @param name The coffee's display name.
     * @param price The base price before any condiments are added.
     */
    public Coffee(String name, double price){
        super(name, price);
    }
}
