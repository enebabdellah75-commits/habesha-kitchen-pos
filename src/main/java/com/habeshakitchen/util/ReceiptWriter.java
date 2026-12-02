package com.habeshakitchen.util;

import com.habeshakitchen.Order;
import com.habeshakitchen.Item;
import com.habeshakitchen.Drink;
import com.habeshakitchen.Side;
import com.habeshakitchen.Topping;
import com.habeshakitchen.Menu;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Creates and saves customer receipts for Habesha Kitchen.
 */
public class ReceiptWriter {

    /**
     * Saves the completed order in the receipts folder.
     *
     * @param order completed customer order
     */
    public static void saveReceipt(Order order) {

        // Create the receipts folder if it does not exist.
        File receiptsFolder = new File("src/main/resources/receipts");

        if (!receiptsFolder.exists()) {
            receiptsFolder.mkdirs();
        }

        // Create a timestamp for the receipt filename.
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String timestamp = LocalDateTime.now().format(formatter);

        File receiptFile = new File(
                receiptsFolder, timestamp + ".txt");

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(receiptFile))) {

            writer.write("========== HABESHA KITCHEN ==========");
            writer.newLine();
            writer.write("Customer Receipt");
            writer.newLine();
            writer.write("Date: " + LocalDateTime.now());
            writer.newLine();
            writer.write("-------------------------------------");
            writer.newLine();

            // Write all platters.
            writer.write("\nPLATTERS");
            writer.newLine();

            for (Item item : order.getItems()) {

                writer.write("\nPlatter: " + item.getPlatterType());
                writer.newLine();
                writer.write("Size: " + item.getSize());
                writer.newLine();

                writer.write("Toppings:");
                writer.newLine();

                for (Topping topping : item.getToppings()) {
                    writer.write("- " + topping.getName()
                            + " x" + topping.getQuantity());
                    writer.newLine();
                }

                double platterPrice =
                        Menu.getPlatterPrice(item.getSize())
                                + item.getToppingsTotal();

                writer.write(String.format(
                        "Platter Price: $%.2f", platterPrice));
                writer.newLine();
            }

            // Write all drinks.
            writer.write("\nDRINKS");
            writer.newLine();

            for (Drink drink : order.getDrinks()) {
                writer.write(drink.getSize() + " " + drink.getName());
                writer.newLine();

                writer.write(String.format(
                        "Price: $%.2f", drink.getPrice()));
                writer.newLine();
            }

            // Write all main sides.
            writer.write("\nMAIN SIDES");
            writer.newLine();

            for (Side side : order.getSides()) {
                writer.write(side.getName() + " - " + side.getType());
                writer.newLine();

                writer.write(String.format(
                        "Price: $%.2f", side.getPrice()));
                writer.newLine();
            }

            // Write the complete order total.
            writer.write("-------------------------------------");
            writer.newLine();

            writer.write(String.format(
                    "TOTAL: $%.2f", order.getTotalPrice()));
            writer.newLine();

            writer.write("========== THANK YOU! ==========");
            writer.newLine();

            System.out.println("\nReceipt saved successfully!");
            System.out.println("Location: " + receiptFile.getPath());

        } catch (IOException e) {
            System.out.println("\nUnable to save the receipt.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}