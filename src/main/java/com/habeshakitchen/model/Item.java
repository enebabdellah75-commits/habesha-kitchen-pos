
package com.habeshakitchen.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customizable food item in the Habesha Kitchen POS.
 * This abstract class provides shared properties and behavior
 * for specific menu items.
 */
public abstract class Item {

    // Stores the selected platter size.
    private String size;

    // Stores the selected injera or base type.
    private String platterType;

    // Stores the toppings selected for this platter.
    private List<Topping> toppings;


    // Indicates whether the customer selected Firfir style.
    private boolean specialOption;

    /**
     * Creates a food item with the selected size and platter type.
     *
     * @param size selected platter size
     * @param platterType selected injera or base type
     */
    public Item(String size, String platterType) {
        this.size = size;
        this.platterType = platterType;


        // Start with an empty topping list so toppings can be added later.
        this.toppings = new ArrayList<>();

        // Firfir style is not selected by default.
        this.specialOption = false;
    }

    // Returns the selected platter size.
    public String getSize() {
        return size;
    }

    // Returns the selected platter or base type.
    public String getPlatterType() {
        return platterType;
    }


    /**
     * Returns the display name of this item.
     * Signature platters override this with their own name.
     *
     * @return the item name
     */
    public String getName() {
        return "Custom Platter";
    }

    /**
     * Adds a topping to this item.
     *
     * @param topping the topping to add
     */
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    /**
     * Returns a copy of the toppings selected for this item.
     * This prevents other classes from directly changing the internal list.
     *
     * @return a copy of the topping list
     */
    public List<Topping> getToppings() {
        return new ArrayList<>(toppings);
    }

    /**
     * Removes a topping from this item.
     *
     * @param topping the topping to remove
     */
    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }
    /**
     * Calculates the combined price of all toppings on this item.
     *
     * @return total cost of the selected toppings
     */
    public double getToppingsTotal() {
        double total = 0.00;

        // Add the price of each selected topping.
        for (Topping topping : toppings) {
            total += topping.getTotalPrice();
        }

        return total;
    }


    // Returns whether Firfir style was selected.
    public boolean isSpecialOption() {
        return specialOption;
    }

    // Updates the Firfir style selection.
    public void setSpecialOption(boolean specialOption) {
        this.specialOption = specialOption;
    }

    /**
     * Gets the total price of the food item.
     *
     * @return total price of the item
     */
    public abstract double getPrice();


}
