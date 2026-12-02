
package com.habeshakitchen.ui;

import java.util.Scanner;

/**
 * Handles the customer-facing menus for Habesha Kitchen POS.
 */
public class UserInterface {

    private Scanner scanner;

    /**
     * Creates the user interface and initializes keyboard input.
     */
    public UserInterface() {
        scanner = new Scanner(System.in);
    }

    /**
     * Displays the home screen until the user chooses to exit.
     */
    public void displayHomeScreen() {

        boolean running = true;

        while (running) {

            System.out.println("\n===== HABESHA KITCHEN =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\nStarting a new order...");
                    break;

                case "0":
                    System.out.println("\nThank you for visiting Habesha Kitchen!");
                    running = false;
                    break;

                default:
                    System.out.println("\nInvalid option. Please choose 1 or 0.");
                    break;
            }
        }
    }
}
