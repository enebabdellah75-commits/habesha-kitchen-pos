
package com.habeshakitchen;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer's order at Habesha Kitchen.
 * An order can contain multiple food items.
 */
public class Order {

    // Stores all food items added to the order.
    private List<Item> items;

    /**
     * Creates a new empty order.
     */
    public Order() {
        this.items = new ArrayList<>();
    }

    /**
     * Adds a food item to the order.
     *
     * @param item food item to add
     */
    public void addItem(Item item) {
        items.add(item);
    }

    /**
     * Returns a copy of all food items in the order.
     * This prevents other classes from directly modifying the internal list.
     *
     * @return a copy of the food items list
     */
    public List<Item> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Removes a food item from the order.
     *
     * @param item food item to remove
     */
    public void removeItem(Item item) {
        items.remove(item);
    }

    /**
     * Removes all food items from the order.
     */
    public void clearItems() {
        items.clear();
    }

    /**
     * Checks whether the order currently has any food items.
     *
     * @return true if the order is empty
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }
}