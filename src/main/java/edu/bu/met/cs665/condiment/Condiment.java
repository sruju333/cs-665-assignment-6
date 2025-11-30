/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Condiment.java
 * Description: This interface defines the behavior for adding condiments such as
 * milk and sugar to beverages. It establishes a contract that all beverage
 * classes must follow, ensuring consistent handling of condiment additions.
 */
package edu.bu.met.cs665.condiment;

import edu.bu.met.cs665.utilities.Unit;

public interface Condiment {
    /**
     * Adds milk units to the beverage.
     * @param milkUnits The number of milk units to add.
     */
    public void addMilk(Unit milkUnits);

    /**
     * Adds sugar units to the beverage.
     * @param sugarUnits The number of sugar units to add.
     */
    public void addSugar(Unit sugarUnits);
}
