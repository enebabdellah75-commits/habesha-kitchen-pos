package com.habeshakitchen.model;

import java.util.List;

/**
 * Stores the menu options and pricing information
 * for the Habesha Kitchen POS application.
 */
public class Menu {

    // Topping categories used throughout the application.
    public static final String MEAT_CATEGORY = "Meat";
    public static final String PREMIUM_CATEGORY = "Premium";
    public static final String REGULAR_CATEGORY = "Regular";
    public static final String CONDIMENT_CATEGORY = "Condiment";

    // Available platter sizes.
    public static final List<String> PLATTER_SIZES =
            List.of("Single", "Combo", "Family");

    // Available platter bases.
    public static final List<String> PLATTER_TYPES =
            List.of("Teff Injera", "Mixed Injera",
                    "Barley Injera", "Rice Bowl");

    // Available meat toppings.
    public static final List<String> MEATS =
            List.of("Doro Wot", "Key Wot", "Beef Tibs",
                    "Lamb Tibs", "Kitfo", "Minchet Abish");

    // Available premium toppings.
    public static final List<String> PREMIUM_TOPPINGS =
            List.of("Ayib", "Boiled Egg",
                    "Niter Kibbeh Drizzle", "Avocado");

    // Regular toppings included with the platter.
    public static final List<String> REGULAR_TOPPINGS =
            List.of("Misir Wot", "Kik Alicha", "Shiro",
                    "Gomen", "Atkilt Wot", "Timatim",
                    "Azifa", "Fosolia", "Buticha");

    // Available condiments.
    public static final List<String> CONDIMENTS =
            List.of("Mitmita", "Berbere", "Awaze",
                    "Senafich", "Datta", "Lemon");

    // Included sides.
    public static final List<String> INCLUDED_SIDES =
            List.of("Extra Injera Roll", "Side Salad");

    // Available drinks.
    public static final List<String> DRINKS =
            List.of("Ethiopian Coffee", "Shai (Spiced Tea)",
                    "Spris", "Soda", "Orange Juice", "Apple Juice");

    // Available drink sizes.
    public static final List<String> DRINK_SIZES =
            List.of("Small", "Medium", "Large");

    // Available main side options.
    public static final List<String> MAIN_SIDES =
            List.of("Lentil Sambusa", "Beef Sambusa");

    // Optional signature platter names.
    public static final List<String> SIGNATURE_ITEMS =
            List.of("Beyaynetu", "Doro Special", "Kitfo Special");

    // Special customization option available for platters.
    public static final String SPECIAL_OPTION = "Firfir Style";

    /**
     * Returns the base price of a platter based on its size.
     *
     * @param size selected platter size
     * @return base platter price
     */
    public static double getPlatterPrice(String size) {

        // Determine the platter price using the selected size.
        switch (size) {
            case "Single":
                return 3.50;
            case "Combo":
                return 7.50;
            case "Family":
                return 9.50;
            default:
                throw new IllegalArgumentException(
                        "Invalid platter size: " + size);
        }
    }
    /**
     * Creates an Injera platter using the selected size and base type.
     *
     * @param size selected platter size
     * @param platterType selected platter base
     * @return a new InjeraPlatter
     */

    /**
     * Creates an Injera platter using the selected size and base type.
     *
     * @param size selected platter size
     * @param platterType selected platter base
     * @return a new InjeraPlatter
     */
    public static InjeraPlatter createPlatter(String size, String platterType) {

        // Make sure the selected size is available on the menu.
        if (!PLATTER_SIZES.contains(size)) {
            throw new IllegalArgumentException("Invalid platter size: " + size);
        }

        // Make sure the selected platter base is available.
        if (!PLATTER_TYPES.contains(platterType)) {
            throw new IllegalArgumentException("Invalid platter type: " + platterType);
        }

        return new InjeraPlatter(size, platterType);
    }

    /**
     * Returns the drink price based on the selected size.
     *
     * @param size selected drink size
     * @return drink price
     */
    public static double getDrinkPrice(String size) {

        // Determine the drink price using the selected size.
        switch (size) {
            case "Small":
                return 2.00;
            case "Medium":
                return 2.50;
            case "Large":
                return 3.00;
            default:
                throw new IllegalArgumentException(
                        "Invalid drink size: " + size);
        }
    }


    /**
     * Returns the price of a main side.
     *
     * @return main side price
     */
    public static double getMainSidePrice() {
        return 1.50;
    }

    /**
     * Creates a main side using the selected side name and type.
     *
     * @param name selected side name
     * @param type selected side type
     * @return a Side object with the correct price
     */
    public static Side createMainSide(String name, String type) {
        return new Side(name, type, getMainSidePrice());
    }

    /**
     * Creates a drink using its name and selected size.
     *
     * @param name selected drink name
     * @param size selected drink size
     * @return a Drink object with the correct price
     */
    public static Drink createDrink(String name, String size) {
        return new Drink(name, size, getDrinkPrice(size));
    }


    /**
     * Returns the meat price based on the selected platter size.
     *
     * @param size selected platter size
     * @return meat price
     */

    public static double getMeatPrice(String size) {

        // Determine the meat price using the selected platter size.
        switch (size) {
            case "Single":
                return 1.00;
            case "Combo":
                return 2.00;
            case "Family":
                return 3.00;
            default:
                throw new IllegalArgumentException(
                        "Invalid platter size: " + size);
        }
    }

    /**
     * Returns the price for an extra meat portion based on platter size.
     *
     * @param size selected platter size
     * @return extra meat price
     */
    public static double getExtraMeatPrice(String size) {

        // Determine the extra meat price using the selected platter size.
        switch (size) {
            case "Single":
                return 0.50;
            case "Combo":
                return 1.00;
            case "Family":
                return 1.50;
            default:
                throw new IllegalArgumentException(
                        "Invalid platter size: " + size);
        }
    }
    /**
     * Returns the premium topping price based on platter size.
     *
     * @param size selected platter size
     * @return premium topping price
     */



    public static double getPremiumToppingPrice(String size) {

        // Determine the premium topping price using platter size.
        switch (size) {
            case "Single":
                return 0.75;
            case "Combo":
                return 1.50;
            case "Family":
                return 2.25;
            default:
                throw new IllegalArgumentException(
                        "Invalid platter size: " + size);
        }

    }
    /**
     * Returns the price for an extra premium topping
     * based on the selected platter size.
     *
     * @param size selected platter size
     * @return extra premium topping price
     */
    public static double getExtraPremiumToppingPrice(String size) {

        // Determine the extra premium topping price using platter size.
        switch (size) {
            case "Single":
                return 0.30;
            case "Combo":
                return 0.60;
            case "Family":
                return 0.90;
            default:
                throw new IllegalArgumentException(
                        "Invalid platter size: " + size);
        }
    }
    /**
     * Returns the price of a regular topping.
     * Regular toppings are included with the platter.
     *
     * @param toppingName selected regular topping
     * @return zero because regular toppings are included
     */
    public static double getRegularToppingPrice(String toppingName) {
        return 0.00;
    }

    /**
     * Returns the price of a condiment.
     * Condiments are included with the platter.
     *
     * @param condimentName selected condiment
     * @return zero because condiments are included
     */
    public static double getCondimentPrice(String condimentName) {
        return 0.00;
    }

    /**
     * Creates a regular topping that is included with the platter.
     *
     * @param name name of the selected regular topping
     * @return a Topping object with no additional cost
     */
    public static Topping createRegularTopping(String name) {
        return new Topping(name, REGULAR_CATEGORY, getRegularToppingPrice(name));
    }

    /**
     * Creates a meat topping using the selected platter size.
     *
     * @param name name of the selected meat
     * @param size selected platter size
     * @return a Topping object with the correct meat price
     */
    public static Topping createMeatTopping(String name, String size) {
        return new Topping(name, MEAT_CATEGORY, getMeatPrice(size));
    }

    /**
     * Creates a premium topping using the selected platter size.
     *
     * @param name name of the selected premium topping
     * @param size selected platter size
     * @return a Topping object with the correct premium topping price
     */
    public static Topping createPremiumTopping(String name, String size) {
        return new Topping(name, PREMIUM_CATEGORY, getPremiumToppingPrice(size));
    }
    /**
     * Creates a condiment that is included with the platter.
     *
     * @param name name of the selected condiment
     * @return a Topping object with no additional cost
     */
    public static Topping createCondiment(String name) {
        return new Topping(name, CONDIMENT_CATEGORY, getCondimentPrice(name));
    }

    /**
     * Creates an extra meat topping with the price based on platter size.
     *
     * @param name name of the selected meat
     * @param size selected platter size
     * @return a Topping object with the extra meat price
     */
    public static Topping createExtraMeatTopping(String name, String size) {
        return new Topping("Extra " + name, MEAT_CATEGORY, getExtraMeatPrice(size));
    }

    /**
     * Creates an extra premium topping based on the selected platter size.
     *
     * @param name name of the selected premium topping
     * @param size selected platter size
     * @return a Topping object with the extra premium topping price
     */
    public static Topping createExtraPremiumTopping(String name, String size) {
        return new Topping("Extra " + name, PREMIUM_CATEGORY, getExtraPremiumToppingPrice(size));
    }
    /**
     * Creates a signature platter using its selected name and size.
     *
     * @param name selected signature platter
     * @param size selected platter size
     * @return the matching signature platter
     */
    public static InjeraPlatter createSignaturePlatter(String name, String size) {

        // Create the selected signature platter.
        switch (name) {
            case "Beyaynetu":
                return new Beyaynetu(size);
            case "Doro Special":
                return new DoroSpecial(size);
            case "Kitfo Special":
                return new KitfoSpecial(size);
            default:
                throw new IllegalArgumentException(
                        "Invalid signature platter: " + name);
        }
    }

}