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

    // Used for the home screen title.
    public static final String CYAN = "\u001B[36m";
}