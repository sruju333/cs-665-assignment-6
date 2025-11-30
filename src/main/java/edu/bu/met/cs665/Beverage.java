/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Beverage.java
 * Description: This abstract class represents a generic beverage in the vending machine.
 * It stores the beverage name, base price, and condiment units for milk and sugar.
 * It enforces maximum condiment limits, calculates total price, and requires subclasses
 * to define their brewing process. Implements the Condiment interface.
 */
package edu.bu.met.cs665;

import edu.bu.met.cs665.condiment.Condiment;
import edu.bu.met.cs665.utilities.Unit;

public abstract class Beverage implements Condiment {

    private static final Integer MAX_MILK_UNIT = 3;
    private static final Integer MAX_SUGAR_UNIT = 3;

    private String beverageName;
    private Double basePrice;
    private Unit milkUnit;
    private Unit sugarUnit;

    /**
     * Constructor that initializes beverage name, price, and default condiment units.
     * @param beverageName Name of the beverage.
     * @param basePrice Base price before condiments.
     */
    Beverage(String beverageName, Double basePrice) {
        this.beverageName = beverageName;
        this.basePrice = basePrice;
        this.milkUnit = new Unit(0);
        this.sugarUnit = new Unit(0);
    }

    // Getters and Setters below
    public Double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }

    public String getBeverageName() {
        return beverageName;
    }

    public void setBeverageName(String beverageName) {
        this.beverageName = beverageName;
    }

    public Unit getMilkUnit() {
        return milkUnit;
    }

    public void setMilkUnit(Unit milkUnit) {
        this.milkUnit = milkUnit;
    }

    public Unit getSugarUnit() {
        return sugarUnit;
    }

    public void setSugarUnit(Unit sugarUnit) {
        this.sugarUnit = sugarUnit;
    }

    /**
     * Adds the given milk units to the beverage, enforcing the maximum allowed limit.
     * @param milkUnit The milk units to add.
     * @throws IllegalArgumentException If the total exceeds the maximum allowed units.
     */
    @Override
    public void addMilk(Unit milkUnit) {
        Integer current = this.milkUnit.getValue();
        Integer added = milkUnit.getValue();

        if (current + added > MAX_MILK_UNIT) {
            throw new IllegalArgumentException("Cannot exceed " + MAX_MILK_UNIT + " units of milk.");
        }

        this.milkUnit = new Unit(current + added);
    }

    /**
     * Adds the given sugar units to the beverage, enforcing the maximum allowed limit.
     * @param sugarUnit The sugar units to add.
     * @throws IllegalArgumentException If the total exceeds the maximum allowed units.
     */
    @Override
    public void addSugar(Unit sugarUnit) {
        Integer current = this.sugarUnit.getValue();
        Integer added = sugarUnit.getValue();

        if (current + added > MAX_SUGAR_UNIT) {
            throw new IllegalArgumentException("Cannot exceed " + MAX_SUGAR_UNIT + " units of sugar.");
        }

        this.sugarUnit = new Unit(current + added);
    }

    /**
     * Calculates the final beverage price including condiment cost.
     * Each milk or sugar unit adds $0.50 to the base price.
     * @return The total price of the beverage.
     */
    public Double getBeveragePrice() {
        Double condimentPrice = (milkUnit.getValue() + sugarUnit.getValue()) * 0.50;
        return this.basePrice + condimentPrice;
    }

    /**
     * Abstract method that defines how each beverage type should be brewed.
     * Implemented by subclasses.
     */
    public abstract void brew();
}

