
package com.habeshakitchen;

import com.habeshakitchen.ui.UserInterface;

/**
 * Main entry point for Habesha Kitchen POS.
 */
public class Application {

    public static void main(String[] args) {

        // Create the user interface.
        UserInterface userInterface = new UserInterface();

        // Display the home screen.
        userInterface.displayHomeScreen();
    }
}

