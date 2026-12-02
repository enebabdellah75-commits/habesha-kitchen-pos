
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
                    displayOrderScreen();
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

    /**
     * Displays the order menu and its available options.
     */
    public void displayOrderScreen() {

        boolean ordering = true;

        while (ordering) {

            System.out.println("\n===== YOUR ORDER =====");
            System.out.println("1) Add Item");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Main Side");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\nAdd Item selected.");
                    break;

                case "2":
                    System.out.println("\nAdd Drink selected.");
                    break;

                case "3":
                    System.out.println("\nAdd Main Side selected.");
                    break;

                case "4":
                    System.out.println("\nCheckout selected.");
                    break;

                case "0":
                    System.out.println("\nOrder cancelled.");
                    ordering = false;
                    break;

                default:
                    System.out.println("\nInvalid option. Please choose 0 through 4.");
                    break;
            }
        }
    }

}
