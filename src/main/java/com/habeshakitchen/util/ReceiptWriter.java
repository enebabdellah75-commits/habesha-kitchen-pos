
package com.habeshakitchen.util;

import com.habeshakitchen.model.Order;
import com.habeshakitchen.model.Item;
import com.habeshakitchen.model.Drink;
import com.habeshakitchen.model.Side;
import com.habeshakitchen.model.Topping;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Saves completed customer orders as receipt files.
 */
public class ReceiptWriter {

    /**
     * Creates a receipt file containing the customer's order details.
     *
     * @param order the completed customer order
     */
    public static void saveReceipt(Order order) {

        // Create the receipts folder if it does not exist.
        File receiptsFolder = new File("src/main/resources/receipts");

        if (!receiptsFolder.exists()) {
            receiptsFolder.mkdirs();
        }
        // Capture the current date and time once for this receipt.
        LocalDateTime receiptDateTime = LocalDateTime.now();

        // Format used for the receipt filename.
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        // Format used for the date printed on the receipt.
        DateTimeFormatter displayFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Format the timestamp for the receipt filename.
        String timestamp = receiptDateTime.format(formatter);


        File receiptFile = new File(
                receiptsFolder, timestamp + ".txt"
        );

        // Write the receipt details to the file.
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(receiptFile))) {

            writer.write("================================");
            writer.newLine();
            writer.write("        HABESHA KITCHEN");
            writer.newLine();
            writer.write("          CUSTOMER RECEIPT");
            writer.newLine();
            writer.write("================================");
            writer.newLine();

            writer.write("Date: " + receiptDateTime.format(displayFormatter));
            writer.newLine();
            writer.newLine();

            // Write platter details.
            for (Item item : order.getItems()) {

                writer.write("Platter: " + item.getName());
                writer.newLine();

                writer.write("Base: " + item.getPlatterType());
                writer.newLine();

                writer.write("Size: " + item.getSize());
                writer.newLine();

                // Include Firfir Style when selected.
                if (item.isSpecialOption()) {
                    writer.write("Special Option: Firfir Style");
                    writer.newLine();
                }

                writer.write("Toppings:");
                writer.newLine();

                // List each topping and its quantity.
                for (Topping topping : item.getToppings()) {

                    writer.write("- " + topping.getName()
                            + " x" + topping.getQuantity()
                            + " - $" + String.format("%.2f",
                            topping.getTotalPrice()));

                    writer.newLine();
                }

                // Get the total price of the platter.
                double platterPrice = item.getPrice();

                writer.write("Platter Total: $"
                        + String.format("%.2f", platterPrice));

                writer.newLine();
                writer.newLine();
            }

            // Write drink details.
            writer.write("DRINKS");
            writer.newLine();

            for (Drink drink : order.getDrinks()) {

                writer.write("- " + drink.getName()
                        + " (" + drink.getSize() + ") - $"
                        + String.format("%.2f", drink.getPrice()));

                writer.newLine();
            }

            writer.newLine();

            // Write main side details.
            writer.write("MAIN SIDES");
            writer.newLine();

            for (Side side : order.getSides()) {

                writer.write("- " + side.getName()
                        + " (" + side.getType() + ") - $"
                        + String.format("%.2f", side.getPrice()));

                writer.newLine();
            }

            writer.newLine();

            // Write the final order total.
            writer.write("--------------------------------");
            writer.newLine();

            writer.write("ORDER TOTAL: $"
                    + String.format("%.2f", order.getTotalPrice()));

            writer.newLine();
            writer.write("================================");
            writer.newLine();
            writer.write("       Thank you for visiting!");
            writer.newLine();
            writer.write("================================");

            System.out.println(
                    "\nReceipt saved successfully: "
                            + receiptFile.getPath()
            );

        } catch (IOException e) {

            // Display an error if the receipt cannot be saved.
            System.out.println(
                    "Error saving receipt: " + e.getMessage()
            );
        }
    }
}
