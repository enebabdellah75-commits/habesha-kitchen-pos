
package com.habeshakitchen;

/**
 * Represents a beverage a customer can order at Habesha Kitchen.
 * Each drink has a name, size, and price.
 */
public class Drink {

    // Stores the selected beverage name.
    private String name;

    // Stores the selected drink size.
    private String size;

    // Stores the price of the drink.
    private double price;

    /**
     * Creates a drink with its name, size, and price.
     *
     * @param name beverage name
     * @param size beverage size
     * @param price beverage price
     */
    public Drink(String name, String size, double price) {
        this.name = name;
        this.size = size;
        this.price = price;
    }

    // Returns the beverage name.
    public String getName() {
        return name;
    }

    // Returns the beverage size.
    public String getSize() {
        return size;
    }

    // Returns the beverage price.
    public double getPrice() {
        return price;
    }
}

