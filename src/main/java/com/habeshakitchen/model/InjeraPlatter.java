package com.habeshakitchen.model;

/**
 * Represents a customizable Injera platter sold at Habesha Kitchen.
 * This class inherits shared properties from the Item class.
 */
public class InjeraPlatter extends Item {

    /**
     * Creates an Injera platter using the selected size and base type.
     *
     * @param size selected platter size
     * @param platterType selected injera or base type
     */
    public InjeraPlatter(String size, String platterType) {
        // Pass the size and platter type to the parent Item constructor.
        super(size, platterType);
    }

    /**
     * Returns the base price of the platter based on its size.
     *
     * @return base platter price
     */
    public double getBasePrice() {
        // Use Menu as the single source for platter pricing.
        return Menu.getPlatterPrice(getSize());
    }
    /**
     * Calculates the total price of the platter.
     *
     * @return base price plus all selected topping costs
     */
    @Override
    public double getPrice() {
        // Add the platter base price and the total topping cost.
        return getBasePrice() + getToppingsTotal();
    }
}
