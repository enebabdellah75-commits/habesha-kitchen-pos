
package com.habeshakitchen.model;

/**
 * Represents a drink ordered at Habesha Kitchen.
 * Each drink has a name, size, and price.
 */
public class Drink {

    // Name of the drink selected by the customer.
    private String name;

    // Size of the drink (Small, Medium, or Large).
    private String size;

    // Price of the selected drink.
    private double price;

    /**
     * Creates a drink with the selected name, size, and price.
     *
     * @param name drink name
     * @param size selected drink size
     * @param price drink price
     */
    public Drink(String name, String size, double price) {
        this.name = name;
        this.size = size;
        this.price = price;
    }

    // Returns the drink name.
    public String getName() {
        return name;
    }

    // Returns the selected drink size.
    public String getSize() {
        return size;
    }

    // Returns the drink price.
    public double getPrice() {
        return price;
    }
}