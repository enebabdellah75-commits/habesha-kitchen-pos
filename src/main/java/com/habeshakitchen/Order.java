
package com.habeshakitchen;

import java.util.ArrayList;

/**
 * Stores all platters, drinks, and main sides
 * belonging to a customer's order.
 */
public class Order {

    // Stores the platters in the order.
    private ArrayList<Item> items;

    // Stores the drinks in the order.
    private ArrayList<Drink> drinks;

    // Stores the main sides in the order.
    private ArrayList<Side> sides;

    // Keeps all order entries in the exact order they were added.
    private ArrayList<Object> orderItems;

    /**
     * Creates an empty order and initializes all lists.
     */
    public Order() {
        items = new ArrayList<>();
        drinks = new ArrayList<>();
        sides = new ArrayList<>();
        orderItems = new ArrayList<>();
    }

    /**
     * Adds a platter to the order.
     *
     * @param item platter to add
     */
    public void addItem(Item item) {
        items.add(item);
        orderItems.add(item);
    }

    /**
     * Adds a drink to the order.
     *
     * @param drink drink to add
     */
    public void addDrink(Drink drink) {
        drinks.add(drink);
        orderItems.add(drink);
    }

    /**
     * Adds a main side to the order.
     *
     * @param side main side to add
     */
    public void addSide(Side side) {
        sides.add(side);
        orderItems.add(side);
    }

    /**
     * Returns a copy of the platter list.
     *
     * @return list of platters
     */
    public ArrayList<Item> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Returns a copy of the drink list.
     *
     * @return list of drinks
     */
    public ArrayList<Drink> getDrinks() {
        return new ArrayList<>(drinks);
    }

    /**
     * Returns a copy of the main side list.
     *
     * @return list of main sides
     */
    public ArrayList<Side> getSides() {
        return new ArrayList<>(sides);
    }

    /**
     * Returns all order entries in the order they were added.
     *
     * @return list containing platters, drinks, and main sides
     */
    public ArrayList<Object> getOrderItems() {
        return new ArrayList<>(orderItems);
    }

    /**
     * Removes a platter from the order.
     *
     * @param item platter to remove
     */
    public void removeItem(Item item) {
        items.remove(item);
        orderItems.remove(item);
    }

    /**
     * Removes a drink from the order.
     *
     * @param drink drink to remove
     */
    public void removeDrink(Drink drink) {
        drinks.remove(drink);
        orderItems.remove(drink);
    }

    /**
     * Removes a main side from the order.
     *
     * @param side main side to remove
     */
    public void removeSide(Side side) {
        sides.remove(side);
        orderItems.remove(side);
    }

    /**
     * Removes all platters from the order.
     */
    public void clearItems() {
        for (Item item : items) {
            orderItems.remove(item);
        }

        items.clear();
    }

    /**
     * Removes all drinks from the order.
     */
    public void clearDrinks() {
        for (Drink drink : drinks) {
            orderItems.remove(drink);
        }

        drinks.clear();
    }

    /**
     * Removes all main sides from the order.
     */
    public void clearSides() {
        for (Side side : sides) {
            orderItems.remove(side);
        }

        sides.clear();
    }

    /**
     * Checks whether the order is empty.
     *
     * @return true if the order contains no platters, drinks, or sides
     */
    public boolean isEmpty() {
        return items.isEmpty()
                && drinks.isEmpty()
                && sides.isEmpty();
    }

    /**
     * Checks whether the order meets the checkout requirements.
     *
     * @return true if the order contains at least one platter, drink, or side
     */
    public boolean canCheckout() {
        return !items.isEmpty()
                || !drinks.isEmpty()
                || !sides.isEmpty();
    }

    /**
     * Calculates the total price of the complete order.
     *
     * @return total order price
     */
    public double getTotalPrice() {

        double total = 0;

        // Add the prices of all platters and their toppings.
        for (Item item : items) {
            total += Menu.getPlatterPrice(item.getSize());
            total += item.getToppingsTotal();
        }

        // Add the prices of all drinks.
        for (Drink drink : drinks) {
            total += drink.getPrice();
        }

        // Add the prices of all main sides.
        for (Side side : sides) {
            total += side.getPrice();
        }

        return total;
    }
}
