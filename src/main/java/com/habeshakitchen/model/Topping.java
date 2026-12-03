package com.habeshakitchen.model;

/**
 * Represents a topping selected for an Injera platter.
 * A topping can belong to different categories and have
 * a price and quantity.
 */
public class Topping {

    // Name of the selected topping.
    private String name;

    // Category of the topping (Meat, Premium, Regular, etc.).
    private String category;

    // Price for one portion of this topping.
    private double price;

    // Number of portions selected.
    private int quantity;

    /**
     * Creates a topping with a default quantity of one.
     *
     * @param name topping name
     * @param category topping category
     * @param price price per portion
     */
    public Topping(String name, String category, double price) {
        this(name, category, price, 1);
    }

    /**
     * Creates a topping with a specified quantity.
     *
     * @param name topping name
     * @param category topping category
     * @param price price per portion
     * @param quantity number of portions
     */
    public Topping(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Returns the topping name.
    public String getName() {
        return name;
    }

    // Returns the topping category.
    public String getCategory() {
        return category;
    }

    // Returns the price per portion.
    public double getPrice() {
        return price;
    }

    // Returns the selected quantity.
    public int getQuantity() {
        return quantity;
    }
    /**
     * Updates the number of portions selected.
     *
     * @param quantity new number of portions
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    // Calculates the total price for the selected quantity.
    public double getTotalPrice() {
        return price * quantity;
    }
}