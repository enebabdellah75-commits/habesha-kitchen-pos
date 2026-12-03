
package com.habeshakitchen.model;

/**
 * Represents an additional side item ordered at Habesha Kitchen.
 * A side can have a name, type, and price.
 */
public class Side {

    // Name of the side item.
    private String name;

    // Type of side, such as Lentil or Beef Sambusa.
    private String type;

    // Price of the side item.
    private double price;

    /**
     * Creates a side item with the selected name, type, and price.
     *
     * @param name side item name
     * @param type side item type
     * @param price side item price
     */
    public Side(String name, String type, double price) {
        this.name = name;
        this.type = type;
        this.price = price;
    }

    // Returns the side item name.
    public String getName() {
        return name;
    }

    // Returns the side item type.
    public String getType() {
        return type;
    }

    // Returns the side item price.
    public double getPrice() {
        return price;
    }
}