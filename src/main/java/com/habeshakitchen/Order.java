
package com.habeshakitchen;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer's order at Habesha Kitchen.
 * An order can contain multiple food items, drinks, and sides.
 */
public class Order {

    // Stores the food items added to the order.
    private List<Item> items;

    /**
     * Creates a new order with an empty list of items.
     */
    public Order() {
        // Initialize the list so items can be added to the order.
        this.items = new ArrayList<>();
    }

    // Adds a food item to the order.
    public void addItem(Item item) {
        items.add(item);
    }

    // Returns all food items currently in the order.
    public List<Item> getItems() {
        return items;
    }
}
