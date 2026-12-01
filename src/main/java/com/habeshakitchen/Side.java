
package com.habeshakitchen;

/**
 * Represents a main side customers can add to their order.
 * Habesha Kitchen offers sides such as Lentil or Beef Sambusa.
 */
public class Side {

    // Stores the name of the side item.
    private String name;

    // Stores the selected side type.
    private String type;

    // Stores the side item price.
    private double price;

    /**
     * Creates a side with its name, type, and price.
     *
     * @param name side name
     * @param type selected side type
     * @param price side price
     */
    public Side(String name, String type, double price) {
        this.name = name;
        this.type = type;
        this.price = price;
    }

    // Returns the side name.
    public String getName() {
        return name;
    }

    // Returns the selected side type.
    public String getType() {
        return type;
    }

    // Returns the side price.
    public double getPrice() {
        return price;
    }
}

