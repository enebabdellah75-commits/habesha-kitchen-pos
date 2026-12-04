
package com.habeshakitchen.model;

/**
 * Represents the Beyaynetu signature platter.
 * The platter starts with a traditional selection of Ethiopian toppings.
 */
public class Beyaynetu extends InjeraPlatter {

    /**
     * Creates a Beyaynetu platter with its default toppings.
     *
     * @param size the selected platter size
     */
    public Beyaynetu(String size) {
        super(size, "Teff Injera");

        // Add the default vegetable and legume dishes.
        addTopping(Menu.createRegularTopping("Misir Wot"));
        addTopping(Menu.createRegularTopping("Shiro"));
        addTopping(Menu.createRegularTopping("Gomen"));
        addTopping(Menu.createRegularTopping("Kik Alicha"));

        // Add Ayib as a premium topping.
        addTopping(Menu.createPremiumTopping("Ayib", size));
    }
}
