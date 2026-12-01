package com.habeshakitchen;

import java.util.List;

/**
 * Stores the menu options and pricing information
 * for the Habesha Kitchen POS application.
 */
public class Menu {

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
}