/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Tea.java
 * Description: This abstract class represents the base structure for all tea beverages
 * in the vending machine. It inherits from the Beverage class and allows specific
 * tea types to define their brewing behavior.
 */
package edu.bu.met.cs665;

public abstract class Tea extends Beverage{

    /**
     * Constructor that initializes the name and base price of the tea.
     * @param name The tea's display name.
     * @param price The base price before any condiments are added.
     */
    public Tea(String name, double price) {
        super(name, price);
    }
}
