

package com.habeshakitchen;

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

        // Determine the base price using the selected platter size.
        switch (getSize()) {
            case "Single":
                return 3.50;
            case "Combo":
                return 7.50;
            case "Family":
                return 9.50;
            default:
                throw new IllegalArgumentException("Invalid platter size: " + getSize());
        }
    }
}
