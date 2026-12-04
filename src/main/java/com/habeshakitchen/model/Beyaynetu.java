package com.habeshakitchen.model;

/**
 * Represents the Beyaynetu signature platter.
 * Includes a traditional selection of Ethiopian dishes.
 */
public class Beyaynetu extends InjeraPlatter {

    /**
     * Creates a Beyaynetu platter with default toppings.
     *
     * @param size selected platter size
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
    @Override
    public String getName() {
        return "Beyaynetu";
    }

}
