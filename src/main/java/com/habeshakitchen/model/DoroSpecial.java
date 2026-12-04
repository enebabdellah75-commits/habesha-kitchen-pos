
package com.habeshakitchen.model;

/**
 * Represents the Doro Special signature platter.
 * Includes traditional chicken stew and premium toppings.
 */
public class DoroSpecial extends InjeraPlatter {

    /**
     * Creates a Doro Special platter with default toppings.
     *
     * @param size selected platter size
     */
    public DoroSpecial(String size) {
        super(size, "Teff Injera");

        // Add Doro Wot as the main meat topping.
        addTopping(Menu.createMeatTopping("Doro Wot", size));

        // Add the default premium toppings.
        addTopping(Menu.createPremiumTopping("Boiled Egg", size));
        addTopping(Menu.createPremiumTopping("Ayib", size));
        addTopping(Menu.createPremiumTopping("Niter Kibbeh Drizzle", size));
    }
    @Override
    public String getName() {
        return "Doro Special";
    }
}
