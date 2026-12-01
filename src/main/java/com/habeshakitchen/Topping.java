package com.habeshakitchen;

/**
 * Represents a topping that customers can add to their platter.
 * Toppings can have different categories and prices.
 */
public class Topping {

    // Stores the name of the topping.
    private String name;

    // Identifies the topping category, such as regular or premium.
    private String category;

    // Stores the price of the topping.
    private double price;

    /**
     * Creates a topping with its name, category, and price.
     *
     * @param name topping name
     * @param category topping category
     * @param price topping price
     */
    public Topping(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Returns the topping name.
    public String getName() {
        return name;
    }

    // Returns the topping category.
    public String getCategory() {
        return category;
    }

    // Returns the topping price.
    public double getPrice() {
        return price;
    }
}
