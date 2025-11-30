
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | SRUJANA NIRANJANKUMAR      |
| Date         | 11/29/2025                 |
| Course       | Fall                       |
| Assignment # | 6                          |

# Assignment Overview

Refactoring of Fully Automated Beverage Vending Machine.

# Refactoring Summary

During development, I identified several code smells in the original
Beverage ordering system and applied targeted refactorings to improve
code quality, maintainability, and adherence to SOLID principles.

## 1. Long Method (Bloater)

**Issue:**
The original `takeOrder()` method handled multiple responsibilities: -
User interaction
- Beverage selection
- Input validation
- Condiment addition
- Price calculation
- Order summary display

This violates the Single Responsibility Principle (SRP) because a single
method should only perform one well-defined task.

**Refactoring:**
Extracted smaller helper methods: - `getBeverageChoice()` --- handles
beverage selection
- `getCondiments()` --- collects milk and sugar units
- `printOrderSummary()` --- displays the final order and price

This improves readability, testability, and maintainability.

------------------------------------------------------------------------

## 2. Primitive Obsession (Bloater)

**Issue:**
Primitive types were used in Beverage Class:

``` java
private double basePrice;
private int milkUnit;
private int sugarUnit;
```

Problems included:
- No validation
- Floating‑point inaccuracies
- Scattered business rules
- Hard to extend

**Refactoring:**
Introduced value objects: - `Unit` for milk/sugar quantity
- Replaced primitives with domain-specific types

**Benefits:**
- Ensures valid values
- Improves domain clarity
- Easier to extend and maintain
- Prevents calculation errors

------------------------------------------------------------------------

## 3. Switch Statements (Object‑Orientation Abuser)

**Issue:**
Beverage selection relied on switch/if‑else chains to instantiate
objects.

Problems:
- Violates OCP
- Reduces polymorphism
- Centralizes creation logic

**Refactoring:**
Implemented **Factory Pattern** (`BeverageFactory`).

Benefits:
- Add new beverages without modifying existing logic
- Enhances polymorphism
- More modular and testable

------------------------------------------------------------------------

## Overall Improvements

-   SRP adhered
-   Primitive obsession removed
-   Factory pattern enables easy extension
-   System is now easier to read, test, maintain, and extend
-   Files were organized into appropriately labeled packages


# Original project details along with procedure to run and test below

In this assignment, I implemented a software application to control a fully automated beverage vending machine. The vending machine can brew different types of **coffee** (Espresso, Americano, Latte, Macchiato) and **tea** (Black Tea, Green Tea, Yellow Tea).

The system allows the user to customize their drinks with condiments (milk and sugar), with a maximum of **3 units each**. Pricing is calculated based on the base price of the beverage plus $0.50 per condiment unit.

The objective was to apply **core Object-Oriented Programming concepts** such as abstraction, inheritance, encapsulation, polymorphism, and interfaces to design a flexible and maintainable solution. Per the assignment instructions, **no design patterns** were used.

# GitHub Repository Link:
https://github.com/sruju333/cs-665-assignment-6

# Implementation Description 


For each assignment, please answer the following:

- Explain the level of flexibility in your implementation, including how new object types can
be easily added or removed in the future.
- Discuss the simplicity and understandability of your implementation, ensuring that it is
easy for others to read and maintain.
- Describe how you have avoided duplicated code and why it is important.
- If applicable, mention any design patterns you have used and explain why they were
chosen.

- **Flexibility**  
  The implementation is flexible and extensible. New beverage types can be easily added in the future by extending either the `Coffee` or `Tea` abstract classes. To add a new drink, a developer only needs to provide a constructor with the beverage’s name and base price, and implement the `brew()` method to describe the preparation steps. This minimizes the need to change existing code, making the system open for extension but closed for modification.

- **Simplicity and Understandability**  
  The class hierarchy is simple and intuitive:
    - `Condiment` interface defines milk/sugar functionality.
    - `Beverage` abstract class implements `Condiment` and defines common attributes and behavior.
    - `Coffee` and `Tea` abstract classes serve as category groupings.
    - Concrete subclasses (e.g., `Espresso`, `BlackTea`) override `brew()` with their specific preparation process.

  This design makes the system easy to read, maintain, and extend by other developers.

- **Avoiding Duplicated Code**  
  Shared behavior, such as condiment handling, validation, pricing, and beverage naming, is centralized in the `Beverage` class. This ensures that code is written once and reused across all subclasses, which reduces maintenance effort, prevents inconsistencies, and makes the implementation more reliable.

- **Design Patterns**  
  No design patterns were applied in this implementation, as specified in the assignment instructions. While the **Strategy** pattern could have been used for beverage selection and brewing, this assignment required demonstrating OOP fundamentals without patterns. Instead, a straightforward `switch` statement was used for beverage selection.


# Maven Commands

## Compile
Type on the command line: 

```bash
mvn clean compile
```


## JUnit Tests

To run, use the following command:
```bash
mvn clean test
```


## Spotbugs

Use the following command:

```bash
mvn spotbugs:gui 
```


## Checkstyle

The following command will generate a report in HTML format that you can open in a web browser. 

```bash
mvn checkstyle:checkstyle
```