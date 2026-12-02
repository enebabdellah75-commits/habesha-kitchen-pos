

package com.habeshakitchen.ui;

import java.util.Scanner;
import com.habeshakitchen.Order;

/**
 * Handles the customer-facing menus for Habesha Kitchen POS.
 */
public class UserInterface {

    private Scanner scanner;
    // Stores the customer's current order.
    private Order currentOrder;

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
                    currentOrder = new Order();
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
                    displayAddItemScreen();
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

    /**
     * Displays the screen for adding a customized Ethiopian platter.
     */
    public void displayAddItemScreen() {

        System.out.println("\n===== ADD ITEM =====");

        System.out.println("Choose a platter size:");
        System.out.println("1) Single");
        System.out.println("2) Combo");
        System.out.println("3) Family");
        System.out.println("0) Back to Order Menu");

        System.out.print("Choose an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.println("\nSingle platter selected.");
                break;

            case "2":
                System.out.println("\nCombo platter selected.");
                break;

            case "3":
                System.out.println("\nFamily platter selected.");
                break;

            case "0":
                System.out.println("\nReturning to order menu...");
                break;

            default:
                System.out.println("\nInvalid option. Please choose 0 through 3.");
                break;
        }
    }
}
