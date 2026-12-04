

package com.habeshakitchen.model;

/**
 * Represents the Kitfo Special signature platter.
 * Includes traditional Kitfo and Ethiopian toppings.
 */
public class KitfoSpecial extends InjeraPlatter {

    /**
     * Creates a Kitfo Special platter with default toppings.
     *
     * @param size selected platter size
     */
    public KitfoSpecial(String size) {
        super(size, "Teff Injera");

        // Add Kitfo as the main meat topping.
        addTopping(Menu.createMeatTopping("Kitfo", size));

        // Add the default premium topping.
        addTopping(Menu.createPremiumTopping("Ayib", size));

        // Add Gomen as a regular topping.
        addTopping(Menu.createRegularTopping("Gomen"));

        // Add Mitmita as a condiment.
        addTopping(Menu.createCondiment("Mitmita"));
    }


    @Override
    public String getName() {
        return "Kitfo Special";
    }


}
