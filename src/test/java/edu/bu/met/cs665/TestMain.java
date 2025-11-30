/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: TestMain.java
 * Description: This file defines the test cases for TestMain class to verify implementation
 */
package edu.bu.met.cs665;

import static org.junit.Assert.assertEquals;

import edu.bu.met.cs665.coffee.Americano;
import edu.bu.met.cs665.coffee.Espresso;
import edu.bu.met.cs665.coffee.Latte;
import edu.bu.met.cs665.tea.BlackTea;
import edu.bu.met.cs665.tea.GreenTea;
import edu.bu.met.cs665.utilities.Unit;
import org.junit.Test;

/**
 * Written unit test cases for testing Automated Beverage Vending Machine
 */

public class TestMain {

    // Implemented 3-5 JUnit tests

    @Test
    public void testEspressoPrice(){
        Espresso espresso = new Espresso();
        espresso.addMilk(new Unit(2));
        espresso.addSugar(new Unit(1));

        assertEquals(2.00, espresso.getBasePrice(), 0);
        assertEquals(espresso.getBeveragePrice(),espresso.getBasePrice()+(0.5*3), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMaxCondimentUnits(){
        GreenTea greenTea = new GreenTea();
        greenTea.addMilk(new Unit(2));
        greenTea.addMilk(new Unit(2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeSugarUnit(){
        Latte latte = new Latte();
        latte.addSugar(new Unit(-10));
    }

    @Test
    public void testMaxValidCondiments() {
        Americano americano = new Americano();
        americano.addMilk(new Unit(3));
        americano.addSugar(new Unit(3));

        assertEquals(Integer.valueOf(3), americano.getMilkUnit().getValue());
        assertEquals(Integer.valueOf(3), americano.getSugarUnit().getValue());

        assertEquals(americano.getBasePrice() + (6 * 0.5), americano.getBeveragePrice(), 0.0001);
    }

    @Test
    public void testNoCondimentsPrice() {
        BlackTea blackTea = new BlackTea();
        assertEquals(blackTea.getBasePrice(), blackTea.getBeveragePrice(), 0.0001);
    }

}
