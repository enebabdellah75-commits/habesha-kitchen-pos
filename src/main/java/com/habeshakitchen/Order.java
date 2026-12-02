
package com.habeshakitchen;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer's order at Habesha Kitchen.
 * An order can contain multiple food items, drinks, and sides.
 */
public class Order {

    // Stores all food items added to the order.
    private List<Item> items;

    // Stores all drinks added to the order.
    private List<Drink> drinks;

    // Stores all main sides added to the order.
    private List<Side> sides;


    /**
     * Creates a new empty order.
     */
    public Order() {
        this.items = new ArrayList<>();
        this.drinks = new ArrayList<>();
        this.sides = new ArrayList<>();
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
     *
     * @return copy of the food items list
     */
    public List<Item> getItems() {
        return new ArrayList<>(items);
    }


    /**
     * Adds a drink to the order.
     *
     * @param drink drink to add
     */
    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    /**
     * Returns a copy of all drinks in the order.
     *
     * @return copy of the drinks list
     */
    public List<Drink> getDrinks() {
        return new ArrayList<>(drinks);
    }

    /**
     * Removes a drink from the order.
     *
     * @param drink drink to remove
     */
    public void removeDrink(Drink drink) {
        drinks.remove(drink);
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
     * Adds a main side to the order.
     *
     * @param side side item to add
     */
    public void addSide(Side side) {
        sides.add(side);
    }

    /**
     * Returns a copy of all sides in the order.
     *
     * @return copy of the sides list
     */
    public List<Side> getSides() {
        return new ArrayList<>(sides);
    }

    /**
     * Removes a side from the order.
     *
     * @param side side item to remove
     */
    public void removeSide(Side side) {
        sides.remove(side);
    }


    /**
     * Removes all drinks from the order.
     */
    public void clearDrinks() {
        drinks.clear();
    }

    /**
     * Removes all sides from the order.
     */
    public void clearSides() {
        sides.clear();
    }

    /**
     * Removes all items, drinks, and sides from the order.
     */
    public void clearOrder() {
        items.clear();
        drinks.clear();
        sides.clear();
    }



    /**
     * Removes all food items from the order.
     */
    public void clearItems() {
        items.clear();
    }

    /**
     * Checks whether the order contains no items, drinks, or sides.
     *
     * @return true if all three lists are empty
     */
    public boolean isEmpty() {
        return items.isEmpty()
                && drinks.isEmpty()
                && sides.isEmpty();
    }

    /**
     * Checks whether the order meets the requirements for checkout.
     * An order must contain at least one platter, drink, or main side.
     *
     * @return true if the order contains at least one item, drink, or side
     */
    public boolean canCheckout() {
        return !items.isEmpty()
                || !drinks.isEmpty()
                || !sides.isEmpty();
    }
    
    /**
     * Calculates the total cost of all items, drinks, and sides in the order.
     *
     * @return total order price
     */
    public double getTotalPrice() {
        double total = 0.00;

        // Add the price of every food item.
        for (Item item : items) {
            if (item instanceof InjeraPlatter) {
                total += ((InjeraPlatter) item).getPrice();
            }
        }

        // Add the price of every drink.
        for (Drink drink : drinks) {
            total += drink.getPrice();
        }

        // Add the price of every main side.
        for (Side side : sides) {
            total += side.getPrice();
        }

        return total;
    }

}

