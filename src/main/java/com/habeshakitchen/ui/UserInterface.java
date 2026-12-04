package com.habeshakitchen.ui;

import java.util.Scanner;
import java.util.List;
import com.habeshakitchen.model.Side;
import com.habeshakitchen.model.*;
import com.habeshakitchen.util.ReceiptWriter;
import com.habeshakitchen.util.ConsoleColors;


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

            // Display the home screen title inside a box.
            System.out.println("\n" + ConsoleColors.BOLD + ConsoleColors.CYAN);
            System.out.println("╔══════════════════════════╗");
            System.out.println("║     HABESHA KITCHEN      ║");
            System.out.println("║   Ethiopian Restaurant   ║");
            System.out.println("╚══════════════════════════╝");
            System.out.print(ConsoleColors.RESET);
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
     * Displays the current order and its available options.
     * Items are displayed in the order they were added.
     */
    public void displayOrderScreen() {

        boolean ordering = true;

        while (ordering) {

            System.out.println("\n===== YOUR ORDER =====");

            // Display the items currently in the order.
            if (currentOrder.getOrderItems().isEmpty()) {

                System.out.println("Your order is currently empty.");

            } else {

                int itemNumber = 1;

                for (Object orderItem : currentOrder.getOrderItems()) {

                    // Display platter information.
                    if (orderItem instanceof Item) {

                        Item item = (Item) orderItem;

                        System.out.println("\n" + itemNumber + ") " + item.getName()
                                + " (" + item.getPlatterType() + ") - " + item.getSize());

                        for (Topping topping : item.getToppings()) {
                            System.out.println("   - " + topping.getName()
                                    + " ($" + String.format("%.2f", topping.getTotalPrice()) + ")");
                        }

                        // Get the total price of the platter.
                        double platterPrice = item.getPrice();

                        System.out.println("   Platter Total: $"
                                + String.format("%.2f", platterPrice));

                        // Display drink information.
                    } else if (orderItem instanceof Drink) {

                        Drink drink = (Drink) orderItem;

                        System.out.println("\n" + itemNumber + ") Drink: "
                                + drink.getName() + " - " + drink.getSize());

                        System.out.println("   Price: $"
                                + String.format("%.2f", drink.getPrice()));

                        // Display main side information.
                    } else if (orderItem instanceof Side) {

                        Side side = (Side) orderItem;

                        System.out.println("\n" + itemNumber + ") Main Side: "
                                + side.getName() + " - " + side.getType());

                        System.out.println("   Price: $"
                                + String.format("%.2f", side.getPrice()));
                    }

                    itemNumber++;
                }

                System.out.println("\nOrder Total: $"
                        + String.format("%.2f", currentOrder.getTotalPrice()));
            }

            System.out.println("\n===== ORDER MENU =====");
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
                    displayAddDrinkScreen();
                    break;

                case "3":
                    displayAddMainSideScreen();
                    break;

                case "4":
                    displayCheckoutScreen();

                    // Return to the home screen if checkout is completed or cancelled.
                    if (currentOrder == null) {
                        ordering = false;
                    }
                    break;

                case "0":
                    // Delete the current order and return to the home screen.
                    currentOrder = null;

                    System.out.println("\nOrder cancelled. Returning to home screen.");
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

        String size;

        switch (choice) {
            case "1":
                size = "Single";
                break;

            case "2":
                size = "Combo";
                break;

            case "3":
                size = "Family";
                break;

            case "0":
                System.out.println("\nReturning to order menu...");
                return;

            default:
                System.out.println("\nInvalid option. Please choose 0 through 3.");
                return;
        }

        System.out.println("\nChoose a platter type:");
        System.out.println("1) Custom Platter");
        System.out.println("2) Beyaynetu");
        System.out.println("3) Doro Special");
        System.out.println("4) Kitfo Special");
        System.out.print("Choose an option: ");
        String platterChoice = scanner.nextLine();

        InjeraPlatter platter;
        String platterType;

        switch (platterChoice) {
            case "1":
                System.out.println("\nChoose a platter base:");
                System.out.println("1) Teff Injera");
                System.out.println("2) Mixed Injera");
                System.out.println("3) Barley Injera");
                System.out.println("4) Rice Bowl");

                System.out.print("Choose an option: ");
                String baseChoice = scanner.nextLine();

                switch (baseChoice) {
                    case "1":
                        platterType = "Teff Injera";
                        break;
                    case "2":
                        platterType = "Mixed Injera";
                        break;
                    case "3":
                        platterType = "Barley Injera";
                        break;
                    case "4":
                        platterType = "Rice Bowl";
                        break;
                    default:
                        System.out.println("Invalid platter base.");
                        return;
                }

                platter = Menu.createPlatter(size, platterType);
                break;

            case "2":
                platter = Menu.createSignaturePlatter("Beyaynetu", size);
                platterType = "Beyaynetu";
                break;

            case "3":
                platter = Menu.createSignaturePlatter("Doro Special", size);
                platterType = "Doro Special";
                break;

            case "4":
                platter = Menu.createSignaturePlatter("Kitfo Special", size);
                platterType = "Kitfo Special";
                break;

            default:
                System.out.println("Invalid platter selection.");
                return;
        }



        // Signature platters: let the customer remove default toppings.
        if (!platterChoice.equals("1")) {

            boolean removingToppings = true;

            while (removingToppings) {

                List<Topping> currentToppings = platter.getToppings();

                System.out.println("\n===== REMOVE TOPPINGS =====");

                for (int i = 0; i < currentToppings.size(); i++) {
                    System.out.println((i + 1) + ") " + currentToppings.get(i).getName());
                }

                System.out.println("0) Keep these toppings");
                System.out.print("Choose a topping to remove: ");

                String removeChoice = scanner.nextLine();

                if (removeChoice.equals("0")) {
                    removingToppings = false;
                } else {
                    try {
                        int removeIndex = Integer.parseInt(removeChoice) - 1;

                        if (removeIndex >= 0 && removeIndex < currentToppings.size()) {
                            Topping removedTopping = currentToppings.get(removeIndex);
                            platter.removeTopping(removedTopping);
                            System.out.println(removedTopping.getName() + " removed!");
                        } else {
                            System.out.println("\nInvalid selection. Try again.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("\nPlease enter a valid number.");
                    }
                }
            }
        }

        // Track whether the platter already has a meat or premium topping.
        boolean hasSelectedMeat = false;
        boolean hasSelectedPremium = false;

        // Signature platters start with toppings, so check them.
        for (Topping topping : platter.getToppings()) {
            if (topping.getCategory().equals(Menu.MEAT_CATEGORY)) {
                hasSelectedMeat = true;
            }
            if (topping.getCategory().equals(Menu.PREMIUM_CATEGORY)) {
                hasSelectedPremium = true;
            }
        }

        // Display available meat options.
        System.out.println("\nChoose a meat:");

        for (int i = 0; i < Menu.MEATS.size(); i++) {
            System.out.println((i + 1) + ") " + Menu.MEATS.get(i));
        }

        System.out.println("0) Skip meat");
        System.out.print("Choose an option: ");

        String meatChoice = scanner.nextLine();

        if (!meatChoice.equals("0")) {

            try {
                int meatIndex = Integer.parseInt(meatChoice) - 1;

                if (meatIndex >= 0 && meatIndex < Menu.MEATS.size()) {

                    String meatName = Menu.MEATS.get(meatIndex);

                    // Create the meat topping using the selected platter size.
                    Topping meat = Menu.createMeatTopping(meatName, size);

                    // Add the meat to the platter.
                    platter.addTopping(meat);

                    hasSelectedMeat = true;

                } else {
                    System.out.println("\nInvalid meat selection.");
                    return;
                }

            } catch (NumberFormatException e) {
                System.out.println("\nPlease enter a valid number.");
                return;
            }
        }

        // Display available premium toppings.
        System.out.println("\nChoose a premium topping:");

        for (int i = 0; i < Menu.PREMIUM_TOPPINGS.size(); i++) {
            System.out.println((i + 1) + ") " + Menu.PREMIUM_TOPPINGS.get(i));
        }

        System.out.println("0) Skip premium topping");
        System.out.print("Choose an option: ");

        String premiumChoice = scanner.nextLine();

        if (!premiumChoice.equals("0")) {

            try {
                int premiumIndex = Integer.parseInt(premiumChoice) - 1;

                if (premiumIndex >= 0
                        && premiumIndex < Menu.PREMIUM_TOPPINGS.size()) {

                    String premiumName = Menu.PREMIUM_TOPPINGS.get(premiumIndex);

                    // Create the premium topping using the selected platter size.
                    Topping premium = Menu.createPremiumTopping(premiumName, size);

                    // Add the premium topping to the platter.
                    platter.addTopping(premium);

                    hasSelectedPremium = true;

                } else {
                    System.out.println("\nInvalid premium topping selection.");
                    return;
                }

            } catch (NumberFormatException e) {
                System.out.println("\nPlease enter a valid number.");
                return;
            }
        }

        // Allow the customer to choose multiple regular toppings.
        boolean addingRegularToppings = true;

        while (addingRegularToppings) {

            System.out.println("\n===== REGULAR TOPPINGS =====");

            for (int i = 0; i < Menu.REGULAR_TOPPINGS.size(); i++) {
                System.out.println((i + 1) + ") " + Menu.REGULAR_TOPPINGS.get(i));
            }

            System.out.println("0) Finish topping selection");
            System.out.print("Choose a topping: ");

            String regularChoice = scanner.nextLine();

            if (regularChoice.equals("0")) {
                addingRegularToppings = false;
                System.out.println("\nFinished selecting regular toppings.");
            } else {
                try {
                    int toppingIndex = Integer.parseInt(regularChoice) - 1;

                    if (toppingIndex >= 0
                            && toppingIndex < Menu.REGULAR_TOPPINGS.size()) {

                        String toppingName = Menu.REGULAR_TOPPINGS.get(toppingIndex);

                        // Regular toppings are included at no extra cost.
                        Topping regularTopping =
                                Menu.createRegularTopping(toppingName);

                        platter.addTopping(regularTopping);

                        System.out.println(toppingName + " added!");

                    } else {
                        System.out.println("\nInvalid selection. Try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("\nPlease enter a valid number.");
                }
            }
        }
        // Allow the customer to add included sides to the platter.
        boolean addingIncludedSides = true;

        while (addingIncludedSides) {

            System.out.println("\n===== INCLUDED SIDES =====");

            for (int i = 0; i < Menu.INCLUDED_SIDES.size(); i++) {
                System.out.println((i + 1) + ") " + Menu.INCLUDED_SIDES.get(i));
            }

            System.out.println("0) Finish included sides");
            System.out.print("Choose an included side: ");

            String sideChoice = scanner.nextLine();

            if (sideChoice.equals("0")) {
                addingIncludedSides = false;
                System.out.println("\nFinished selecting included sides.");
            } else {
                try {
                    int sideIndex = Integer.parseInt(sideChoice) - 1;

                    if (sideIndex >= 0 && sideIndex < Menu.INCLUDED_SIDES.size()) {

                        String sideName = Menu.INCLUDED_SIDES.get(sideIndex);

                        // Included sides are free regular toppings.
                        Topping includedSide = Menu.createRegularTopping(sideName);

                        platter.addTopping(includedSide);

                        System.out.println(sideName + " added!");
                    } else {
                        System.out.println("\nInvalid selection. Try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("\nPlease enter a valid number.");
                }
            }
        }

        // Allow the customer to choose multiple condiments.
        boolean addingCondiments = true;

        while (addingCondiments) {

            System.out.println("\n===== CONDIMENTS =====");

            for (int i = 0; i < Menu.CONDIMENTS.size(); i++) {
                System.out.println((i + 1) + ") " + Menu.CONDIMENTS.get(i));
            }

            System.out.println("0) Finish condiment selection");
            System.out.print("Choose a condiment: ");

            String condimentChoice = scanner.nextLine();

            if (condimentChoice.equals("0")) {
                addingCondiments = false;
                System.out.println("\nFinished selecting condiments.");
            } else {
                try {
                    int condimentIndex = Integer.parseInt(condimentChoice) - 1;

                    if (condimentIndex >= 0
                            && condimentIndex < Menu.CONDIMENTS.size()) {

                        String condimentName = Menu.CONDIMENTS.get(condimentIndex);

                        // Condiments are included at no extra cost.
                        Topping condiment = Menu.createCondiment(condimentName);

                        platter.addTopping(condiment);

                        System.out.println(condimentName + " added!");

                    } else {
                        System.out.println("\nInvalid selection. Try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("\nPlease enter a valid number.");
                }
            }
        }

        // Allow extra meat and premium portions only when a base
        // meat or premium topping was selected.

        if (hasSelectedMeat || hasSelectedPremium) {

            // Allow the customer to add multiple extra meat portions
            // only if a regular meat was selected.
            if (hasSelectedMeat) {

                boolean addingExtraMeat = true;

                while (addingExtraMeat) {

                    System.out.println("\n===== EXTRA MEAT =====");

                    for (int i = 0; i < Menu.MEATS.size(); i++) {
                        System.out.println((i + 1) + ") " + Menu.MEATS.get(i));
                    }

                    System.out.println("0) Finish extra meat selection");
                    System.out.print("Choose an extra meat: ");

                    String extraMeatChoice = scanner.nextLine();

                    if (extraMeatChoice.equals("0")) {
                        addingExtraMeat = false;
                        System.out.println("\nFinished selecting extra meat.");
                    } else {
                        try {
                            int meatIndex = Integer.parseInt(extraMeatChoice) - 1;

                            if (meatIndex >= 0 && meatIndex < Menu.MEATS.size()) {

                                String meatName = Menu.MEATS.get(meatIndex);

                                // Create and add the extra meat portion.
                                Topping extraMeat =
                                        Menu.createExtraMeatTopping(meatName, size);

                                platter.addTopping(extraMeat);

                                System.out.println(meatName + " extra portion added!");

                            } else {
                                System.out.println("\nInvalid selection. Try again.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("\nPlease enter a valid number.");
                        }
                    }
                }
            }

            // Allow the customer to add multiple extra premium portions
            // only if a premium topping was selected.

            if (hasSelectedPremium) {

                boolean addingExtraPremium = true;

                while (addingExtraPremium) {

                    System.out.println("\n===== EXTRA PREMIUM TOPPINGS =====");

                    for (int i = 0; i < Menu.PREMIUM_TOPPINGS.size(); i++) {
                        System.out.println((i + 1) + ") " + Menu.PREMIUM_TOPPINGS.get(i));
                    }

                    System.out.println("0) Finish extra premium toppings");
                    System.out.print("Choose an extra premium topping: ");

                    String extraPremiumChoice = scanner.nextLine();

                    if (extraPremiumChoice.equals("0")) {
                        addingExtraPremium = false;
                        System.out.println("\nFinished selecting extra premium toppings.");
                    } else {
                        try {
                            int premiumIndex = Integer.parseInt(extraPremiumChoice) - 1;

                            if (premiumIndex >= 0
                                    && premiumIndex < Menu.PREMIUM_TOPPINGS.size()) {

                                String premiumName = Menu.PREMIUM_TOPPINGS.get(premiumIndex);

                                // Create and add the extra premium portion.
                                Topping extraPremium =
                                        Menu.createExtraPremiumTopping(premiumName, size);

                                platter.addTopping(extraPremium);

                                System.out.println(premiumName + " extra portion added!");

                            } else {
                                System.out.println("\nInvalid selection. Try again.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("\nPlease enter a valid number.");
                        }
                    }
                }
            }

        }


        // Ask whether the customer wants Firfir Style.
        System.out.println("\n===== SPECIAL CUSTOMIZATION =====");
        System.out.println("1) Firfir Style");
        System.out.println("0) Skip");
        System.out.print("Choose an option: ");

        String specialChoice = scanner.nextLine();

        if (specialChoice.equals("1")) {

            // Apply the free special customization.
            platter.setSpecialOption(true);

            System.out.println("\nFirfir Style selected!");

        } else if (specialChoice.equals("0")) {

            System.out.println("\nNo special customization selected.");

        } else {

            System.out.println("\nInvalid selection. Skipping special customization.");
        }

        // Add the completed platter to the current order.
        currentOrder.addItem(platter);

        System.out.println("\n" + size + " " + platterType + " added to your order!");
    }

    /**
     * Displays the screen for adding a drink to the current order.
     * The customer selects a drink flavor and size.
     */
    private void displayAddDrinkScreen() {

        System.out.println("\n===== ADD DRINK =====");

        // Display available drink flavors.
        for (int i = 0; i < Menu.DRINKS.size(); i++) {
            System.out.println((i + 1) + ") " + Menu.DRINKS.get(i));
        }

        System.out.print("Choose a drink: ");
        String drinkChoice = scanner.nextLine();

        try {
            int drinkIndex = Integer.parseInt(drinkChoice) - 1;

            if (drinkIndex < 0 || drinkIndex >= Menu.DRINKS.size()) {
                System.out.println("\nInvalid drink selection.");
                return;
            }

            String drinkName = Menu.DRINKS.get(drinkIndex);

            // Display available drink sizes.
            System.out.println("\n===== DRINK SIZE =====");

            for (int i = 0; i < Menu.DRINK_SIZES.size(); i++) {
                System.out.println((i + 1) + ") " + Menu.DRINK_SIZES.get(i));
            }

            System.out.print("Choose a size: ");
            String sizeChoice = scanner.nextLine();

            int sizeIndex = Integer.parseInt(sizeChoice) - 1;

            if (sizeIndex < 0 || sizeIndex >= Menu.DRINK_SIZES.size()) {
                System.out.println("\nInvalid size selection.");
                return;
            }

            String drinkSize = Menu.DRINK_SIZES.get(sizeIndex);

            // Create the drink and add it to the current order.
            Drink drink = Menu.createDrink(drinkName, drinkSize);
            currentOrder.addDrink(drink);

            System.out.println("\n" + drinkSize + " " + drinkName + " added!");
            System.out.printf("Price: $%.2f%n", drink.getPrice());

        } catch (NumberFormatException e) {
            System.out.println("\nPlease enter a valid number.");
        }
    }
    /**
     * Displays the screen for adding a main side to the current order.
     * The customer selects a side type.
     */
    private void displayAddMainSideScreen() {

        System.out.println("\n===== ADD MAIN SIDE =====");

        // Display available main side options.
        for (int i = 0; i < Menu.MAIN_SIDES.size(); i++) {
            System.out.println((i + 1) + ") " + Menu.MAIN_SIDES.get(i));
        }

        System.out.print("Choose a main side: ");
        String sideChoice = scanner.nextLine();

        try {
            int sideIndex = Integer.parseInt(sideChoice) - 1;

            if (sideIndex < 0 || sideIndex >= Menu.MAIN_SIDES.size()) {
                System.out.println("\nInvalid side selection.");
                return;
            }

            String sideName = Menu.MAIN_SIDES.get(sideIndex);

            // Create the main side and add it to the current order.
            Side side = Menu.createMainSide(sideName, "Regular");
            currentOrder.addSide(side);

            System.out.println("\n" + sideName + " added!");
            System.out.printf("Price: $%.2f%n", side.getPrice());

        } catch (NumberFormatException e) {
            System.out.println("\nPlease enter a valid number.");
        }
    }
    /**
     * Displays the current order and asks the customer to confirm or cancel.
     */
    private void displayCheckoutScreen() {

        // Check whether the order contains at least one item.
        if (!currentOrder.canCheckout()) {
            System.out.println("\nYour order is empty. Please add a platter, drink, or main side before checkout.");
            return;
        }

        System.out.println("\n========== CHECKOUT ==========");

        // Display all platters in the order.
        System.out.println("\n===== PLATTERS =====");

        for (int i = 0; i < currentOrder.getItems().size(); i++) {

            Item item = currentOrder.getItems().get(i);

            System.out.println("\nPlatter " + (i + 1));
            System.out.println("Platter: " + item.getName());
            System.out.println("Base: " + item.getPlatterType());
            System.out.println("Size: " + item.getSize());

            // Display the special customization if selected.
            if (item.isSpecialOption()) {
                System.out.println("Special Option: Firfir Style");
            }

            System.out.println("Toppings:");

            for (Topping topping : item.getToppings()) {
                System.out.println("- " + topping.getName()
                        + " x" + topping.getQuantity());
            }

            // Display the total price of the platter.
            System.out.printf("Platter Price: $%.2f%n", item.getPrice());
        }

        // Display all drinks in the order.
        System.out.println("\n===== DRINKS =====");

        for (Drink drink : currentOrder.getDrinks()) {
            System.out.println(drink.getSize() + " " + drink.getName());
            System.out.printf("Price: $%.2f%n", drink.getPrice());
        }

        // Display all main sides in the order.
        System.out.println("\n===== MAIN SIDES =====");

        for (Side side : currentOrder.getSides()) {
            System.out.println(side.getName() + " - " + side.getType());
            System.out.printf("Price: $%.2f%n", side.getPrice());
        }

        // Display the complete order total.
        System.out.println("\n==============================");
        System.out.printf("TOTAL: $%.2f%n", currentOrder.getTotalPrice());
        System.out.println("==============================");

// Ask the customer to confirm or cancel the order.
        System.out.println("\n1) Confirm Order");
        System.out.println("0) Cancel Order");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine();

        if (choice.equals("1")) {

            // Save the completed order as a receipt.
            ReceiptWriter.saveReceipt(currentOrder);

            // Clear the completed order.
            currentOrder = null;

            System.out.println("\nThank you for ordering at Habesha Kitchen!");

        } else if (choice.equals("0")) {

            // Cancel the current order.
            currentOrder = null;

            System.out.println("\nOrder cancelled. Returning home.");

        } else {

            // Handle an invalid selection.
            System.out.println("\nInvalid selection. Returning to order screen.");
        }
    }
}
