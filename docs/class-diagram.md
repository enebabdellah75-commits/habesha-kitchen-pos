

# Habesha Kitchen POS - Initial Class Diagram

## Project Overview

Habesha Kitchen is a command-line point-of-sale application for an Ethiopian restaurant. Customers can customize an injera platter, add drinks or sides, review their order, and complete checkout.

## Initial Class Design

```mermaid
classDiagram

    class Item {
        <<abstract>>
        -String size
        -String platterType
        -List~Topping~ toppings
        -boolean specialOption
    }

    class InjeraPlatter {
        +InjeraPlatter(String size, String platterType)
    }

    class Topping {
        -String name
        -String category
        -double price
        +getName() String
        +getCategory() String
        +getPrice() double
    }

    class Order {
        -List~Item~ items
        +Order()
        +addItem(Item item) void
        +getItems() List~Item~
    }

    class Drink {
        -String name
        -String size
        -double price
        +Drink(String name, String size, double price)
        +getName() String
        +getSize() String
        +getPrice() double
    }

    class Side {
        -String name
        -String type
        -double price
        +Side(String name, String type, double price)
        +getName() String
        +getType() String
        +getPrice() double
    }

    Item <|-- InjeraPlatter
    Item --> Topping
    Order --> Item
```

## Core Product

- Main product: Injera platter
- Product sizes: Single, Combo, Family
- Platter types: Teff Injera, Mixed Injera, Barley Injera, Rice Bowl
- Toppings: Meats, premium toppings, regular toppings
- Condiments: Mitmita, Berbere, Awaze, Senafich, Datta, Lemon
- Sides: Extra Injera Roll, Side Salad
- Special customization: Firfir style

## Initial Design Notes

- Item will be an abstract class to support customizable food items.
- InjeraPlatter will represent the restaurant's main customizable product.
- Topping will support different topping categories and prices.
- Order will manage the food items currently selected by the customer.
- Drink will represent beverages added to an order.
- Side will represent main side items added to an order.
- Receipt will handle saving completed order details.
- OrderManager will control the order process.

This diagram is an initial design and may change as the project progresses.

## Capstone Development Checklist

### Planning
- [x] Create initial class diagram
- [x] Document core product
- [x] Document initial design decisions

### Development
- [x] Create Java packages and foundational classes
- [ ] Implement the core product
- [ ] Implement toppings and customization
- [ ] Implement drinks and sides
- [ ] Implement order management
- [ ] Calculate order totals
- [ ] Implement checkout and receipt
- [ ] Save receipts to files
- [ ] Test the application

### Finalization
- [ ] Review code and comments
- [ ] Test all menu options
- [ ] Update project documentation
- [ ] Final Git commit and push
