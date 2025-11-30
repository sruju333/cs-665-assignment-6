/**
 * Name: SRUJANA NIRANJANKUMAR
 * Course: CS-665 Software Designs & Patterns
 * Date: 11/29/2025
 * File Name: Main.java
 * Description: This class represents a fully automatic beverage vending machine.
 * It displays a menu of available drinks, brews the selected beverage, allows the addition of condiments,
 * and shows the final price. The program continues to operate until the user chooses to exit. It applies
 * core object-oriented programming principles such as abstraction, inheritance, encapsulation, and
 * polymorphism using abstract classes and interfaces, without incorporating design patterns.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.condiment.Condiments;
import edu.bu.met.cs665.utilities.Unit;
import edu.bu.met.cs665.factory.BeverageFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * This is the Main class.
 */
public class Main {

  /**
   * A main method to run examples.
   * You may use this method for development purposes as you start building your
   * assignments/final project.  This could prove convenient to test as you are developing.
   * However, please note that every assignment/final projects requires JUnit tests.
   */

  public static void main(String[] args) {

    displayCafeMenu();

    takeOrder();

    System.out.println("Thanks for coming ~ !");

  }

  /**
   * This method displays MENU with beverages
   * that are available for brewing...
   * The method doesn't return anything
   * @return void
   */
  public static void displayCafeMenu(){
    System.out.println("**** MENU Café ****");
    ArrayList<String> menu = new ArrayList<>(Arrays.asList("Espresso", "Americano", "Latte", "Macchiato",
            "Black Tea", "Green Tea", "Yellow Tea"));
    for(String item : menu){
      System.out.println(item);
    }
    System.out.println("**** WELCOME ****");
  }

  /**
   * Handles the complete beverage ordering workflow.
   * This method repeatedly prompts the user to select a beverage, uses the {@link BeverageFactory} to
   * create the appropriate beverage object, and invokes its brewing process. It then collects the user's
   * chosen condiment units, applies them to the beverage, and displays a final order summary including the
   * total cost. The loop continues until the user enters "exit".
   */
  public static void takeOrder() {
      Scanner scanner = new Scanner(System.in);

      while (true) {
          String beverageName = getBeverageChoice(scanner);

          if (beverageName.equalsIgnoreCase("exit")) {
              break;
          }

          Beverage beverageObj = BeverageFactory.create(beverageName);
          if (beverageObj == null) {
              System.out.println("Invalid beverage");
              continue;
          }

          beverageObj.brew();

          Condiments c = getCondiments(scanner);
          beverageObj.addMilk(c.getMilk());
          beverageObj.addSugar(c.getSugar());

          printOrderSummary(beverageName, beverageObj);
      }
  }

    /**
     * Prompts the user to choose a beverage from the available options.
     * Reads the user's input and returns the entered beverage name.
     * If the user types "exit", this signals the ordering loop to stop.
     *
     * @param scanner the input scanner for user interaction
     * @return the beverage name entered by the user
     */
    private static String getBeverageChoice(Scanner scanner) {
        System.out.println("What would you like to drink? Type exit to leave...");
        return scanner.nextLine();
    }

    /**
     * Collects the number of milk and sugar units the user wants to add to the beverage.
     * Prompts the user for 0–3 units of each condiment and returns a
     * {@link Condiments} object containing the chosen quantities.
     *
     * @param scanner the input scanner for user interaction
     * @return a Condiments object holding the milk and sugar units
     */
    private static Condiments getCondiments(Scanner scanner) {
        System.out.println("Add milk or sugar? Enter 0-3 units");

        System.out.print("Milk units - ");
        Integer milkUnits = scanner.nextInt();

        System.out.print("Sugar units - ");
        Integer sugarUnits = scanner.nextInt();

        scanner.nextLine();  // clear buffer

        Unit milk = new Unit(milkUnits);
        Unit sugar = new Unit(sugarUnits);

        return new Condiments(milk, sugar);
    }

    /**
     * Displays the final summary of the user's order.
     * Shows the beverage name in uppercase and the total calculated price,
     * including the base beverage cost and any added condiments.
     *
     * @param beverageName the name of the beverage ordered
     * @param beverage the beverage object containing the final price
     */
    private static void printOrderSummary(String beverageName, Beverage beverage) {
        System.out.println("Here is your " + beverageName.toUpperCase() +
                "\nYour total cost is: " + beverage.getBeveragePrice());
    }

}
