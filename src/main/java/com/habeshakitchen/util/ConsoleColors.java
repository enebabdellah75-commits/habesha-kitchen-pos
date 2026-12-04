package com.habeshakitchen.util;

/**
 * Stores color codes used to style text in the console.
 * These colors are only used on the screen, never in receipt files.
 */
public class ConsoleColors {

    // Resets the text back to the normal console color.
    public static final String RESET = "\u001B[0m";

    // Makes text bold.
    public static final String BOLD = "\u001B[1m";

    // Used for error messages.
    public static final String RED = "\u001B[31m";

    // Used for success messages.
    public static final String GREEN = "\u001B[32m";

    // Used for screen titles.
    public static final String YELLOW = "\u001B[33m";

    // Used for the restaurant name.
    public static final String CYAN = "\u001B[36m";
}