package com.habeshakitchen;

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
}
