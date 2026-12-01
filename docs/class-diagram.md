
# Habesha Kitchen POS - Initial Class Diagram

## Project Overview
Habesha Kitchen is a command-line point-of-sale application for an Ethiopian restaurant. Customers can customize an injera platter, add drinks or sides, review their order, and complete checkout.

## Initial Class Design

```mermaid
classDiagram

    class Order {
        -List~Item~ items
        -List~Drink~ drinks
        -List~Side~ sides
        +addItem(Item item)
        +addDrink(Drink drink)
        +addSide(Side side)
        +calculateTotal() double
        +displayOrder()
    }

    class Item {
        <<abstract>>
        -String size
        -String platterType
        -List~Topping~ toppings
        -boolean specialOption
        +calculatePrice() double
        +displayDetails()
    }

    class InjeraPlatter {
        +calculatePrice() double
        +displayDetails()
    }

    class Topping {
        -String name
        -String category
        -double price
        +getPrice() double
    }

    class Drink {
        -String name
        -String size
        -double price
        +getPrice() double
    }

    class Side {
        -String name
        -double price
        +getPrice() double
    }

    class Receipt {
        +generateReceipt(Order order)
        +saveReceipt()
    }

    class OrderManager {
        +startOrder()
        +processOrder()
        +checkout()
    }

    Item <|-- InjeraPlatter
    Order --> Item
    Order --> Drink
    Order --> Side
    Item --> Topping
    OrderManager --> Order
    Receipt --> Order
```

## Core Product
- Main product: Injera platter
- Product sizes: Small, Medium, Large
- Platter types: To be finalized
- Toppings: To be finalized
- Special customization: To be finalized

## Initial Design Notes
- Item will be an abstract class to support customizable food items.
- InjeraPlatter will represent the restaurant's main customizable product.
- Topping will support different topping categories and prices.
- Order will manage the items, drinks, and sides selected by the customer.
- Receipt will handle saving completed order details.
- OrderManager will control the order process.

This diagram is an initial design and may change as the project progresses.

## Capstone Development Checklist

### Planning
- [x] Create initial class diagram
- [x] Document core product
- [x] Document initial design decisions

### Development
- [ ] Create Java packages and classes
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
