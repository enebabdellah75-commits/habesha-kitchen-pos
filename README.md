# Habesha Kitchen POS

## Project Description

Habesha Kitchen POS is a Java command-line point-of-sale application designed for an Ethiopian restaurant. The application allows customers to create and customize injera platters, select toppings, add drinks and main sides, and complete their orders.

The application calculates prices based on platter sizes and selected toppings. Customers can review their orders before checkout. Once an order is confirmed, a receipt containing the order details and total price is automatically saved as a text file.

## Main Features

- Create and manage customer orders.
- Choose from three platter sizes: Single, Combo, and Family.
- Select different platter bases.
- Customize platters with meat, premium toppings, regular toppings, and condiments.
- Add extra meat and premium topping portions.
- Choose Firfir Style as a special customization.
- Add drinks in Small, Medium, or Large sizes.
- Add main sides, including Lentil Sambusa and Beef Sambusa.
- Display all order items and their prices.
- Calculate the total order price.
- Confirm or cancel customer orders.
- Prevent checkout when an order is empty.
- Allow drink-only and side-only orders.
- Automatically generate timestamped customer receipts.
- Save each confirmed order in a separate text file.
- **Bonus:** Signature platters (Beyaynetu, Doro Special, Kitfo Special) that come with default toppings, which customers can customize by removing or adding toppings.
- Colored, boxed home screen title in the console.

## Menu Options and Pricing

### Injera Platters

| Size | Base Price |
|---|---:|
| Single | $3.50 |
| Combo | $7.50 |
| Family | $9.50 |

**Platter Bases**
- Teff Injera
- Mixed Injera
- Barley Injera
- Rice Bowl

### Toppings

| Topping Category | Single | Combo | Family |
|---|---:|---:|---:|
| Meat | $1.00 | $2.00 | $3.00 |
| Extra Meat | $0.50 | $1.00 | $1.50 |
| Premium Topping | $0.75 | $1.50 | $2.25 |
| Extra Premium Topping | $0.30 | $0.60 | $0.90 |
| Regular Toppings | Included | Included | Included |
| Condiments | Included | Included | Included |

### Signature Platters (Bonus)

| Platter | Default Toppings |
|---|---|
| Beyaynetu | Misir Wot, Shiro, Gomen, Kik Alicha, Ayib |
| Doro Special | Doro Wot, Boiled Egg, Ayib, Niter Kibbeh Drizzle |
| Kitfo Special | Kitfo, Ayib, Gomen, Mitmita |

Signature platters use Teff Injera and the same size-based pricing as a custom platter: the base price plus the price of each topping. Customers can remove any default topping and then add more toppings, extras, and Firfir Style.

### Drinks

| Size | Price |
|---|---:|
| Small | $2.00 |
| Medium | $2.50 |
| Large | $3.00 |

### Main Sides

| Side | Price |
|---|---:|
| Lentil Sambusa | $1.50 |
| Beef Sambusa | $1.50 |

## Technologies Used

- Java 17
- IntelliJ IDEA
- Maven
- Git and GitHub

## Project Structure

```text
habesha-kitchen-pos/
│
├── docs/
│   ├── class-diagram.md
│   └── class-diagram.png
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/habeshakitchen/
│   │   │       ├── model/
│   │   │       │   ├── Beyaynetu.java
│   │   │       │   ├── DoroSpecial.java
│   │   │       │   ├── Drink.java
│   │   │       │   ├── InjeraPlatter.java
│   │   │       │   ├── Item.java
│   │   │       │   ├── KitfoSpecial.java
│   │   │       │   ├── Menu.java
│   │   │       │   ├── Order.java
│   │   │       │   ├── Side.java
│   │   │       │   └── Topping.java
│   │   │       ├── ui/
│   │   │       │   └── UserInterface.java
│   │   │       ├── util/
│   │   │       │   ├── ConsoleColors.java
│   │   │       │   └── ReceiptWriter.java
│   │   │       └── Application.java
│   │   │
│   │   └── resources/
│   │       └── receipts/
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
└── README.md
```

## How to Run the Application

### Requirements

- Java Development Kit (JDK) 17 or later
- IntelliJ IDEA
- Maven

### Running in IntelliJ IDEA

1. Clone or download the `habesha-kitchen-pos` repository from GitHub.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to load and resolve the project dependencies.
4. Open `Application.java`.
5. Click the green Run button next to the `main` method.
6. Follow the instructions displayed in the Run window to create an order.

## Customer Receipt System

When a customer confirms an order, the application automatically creates a receipt inside:

```text
src/main/resources/receipts/
```

Each receipt is saved as a separate `.txt` file using the following filename format:

```text
yyyyMMdd-HHmmss.txt
```

Example:

```text
20261202-125629.txt
```

Each receipt includes:
- Order date and time
- Platter types and sizes
- Special customization options
- Selected toppings and quantities
- Individual item prices
- Drinks and main sides
- Complete order total

Cancelled orders do not generate receipts.

## Class Diagram

![Habesha Kitchen Class Diagram](docs/class-diagram.png)

### Diagram Code (Mermaid)

```mermaid
classDiagram
    direction TB

    namespace main {
        class Application {
            +main(String[] args)$ void
        }
    }

    namespace ui {
        class UserInterface {
            -Scanner scanner
            -Order currentOrder
            +UserInterface()
            +displayHomeScreen() void
            +displayOrderScreen() void
            +displayAddItemScreen() void
            -displayAddDrinkScreen() void
            -displayAddMainSideScreen() void
            -displayCheckoutScreen() void
        }
    }

    namespace model {
        class Menu {
            +String MEAT_CATEGORY$
            +String PREMIUM_CATEGORY$
            +String REGULAR_CATEGORY$
            +String CONDIMENT_CATEGORY$
            +List~String~ PLATTER_SIZES$
            +List~String~ PLATTER_TYPES$
            +List~String~ MEATS$
            +List~String~ PREMIUM_TOPPINGS$
            +List~String~ REGULAR_TOPPINGS$
            +List~String~ CONDIMENTS$
            +List~String~ INCLUDED_SIDES$
            +List~String~ DRINKS$
            +List~String~ DRINK_SIZES$
            +List~String~ MAIN_SIDES$
            +List~String~ SIGNATURE_ITEMS$
            +String SPECIAL_OPTION$
            +getPlatterPrice(String size)$ double
            +getDrinkPrice(String size)$ double
            +getMainSidePrice()$ double
            +getMeatPrice(String size)$ double
            +getExtraMeatPrice(String size)$ double
            +getPremiumToppingPrice(String size)$ double
            +getExtraPremiumToppingPrice(String size)$ double
            +getRegularToppingPrice(String toppingName)$ double
            +getCondimentPrice(String condimentName)$ double
            +createPlatter(String size, String platterType)$ InjeraPlatter
            +createSignaturePlatter(String name, String size)$ InjeraPlatter
            +createDrink(String name, String size)$ Drink
            +createMainSide(String name, String type)$ Side
            +createMeatTopping(String name, String size)$ Topping
            +createPremiumTopping(String name, String size)$ Topping
            +createRegularTopping(String name)$ Topping
            +createCondiment(String name)$ Topping
            +createExtraMeatTopping(String name, String size)$ Topping
            +createExtraPremiumTopping(String name, String size)$ Topping
        }

        class Order {
            -ArrayList~Item~ items
            -ArrayList~Drink~ drinks
            -ArrayList~Side~ sides
            -ArrayList~Object~ orderItems
            +Order()
            +addItem(Item item) void
            +addDrink(Drink drink) void
            +addSide(Side side) void
            +getItems() ArrayList~Item~
            +getDrinks() ArrayList~Drink~
            +getSides() ArrayList~Side~
            +getOrderItems() ArrayList~Object~
            +removeItem(Item item) void
            +removeDrink(Drink drink) void
            +removeSide(Side side) void
            +clearItems() void
            +clearDrinks() void
            +clearSides() void
            +isEmpty() boolean
            +canCheckout() boolean
            +getTotalPrice() double
        }

        class Item {
            <<abstract>>
            -String size
            -String platterType
            -List~Topping~ toppings
            -boolean specialOption
            +Item(String size, String platterType)
            +getSize() String
            +getPlatterType() String
            +getName() String
            +getToppings() List~Topping~
            +addTopping(Topping topping) void
            +removeTopping(Topping topping) void
            +getToppingsTotal() double
            +isSpecialOption() boolean
            +setSpecialOption(boolean specialOption) void
            +getPrice()* double
        }

        class InjeraPlatter {
            +InjeraPlatter(String size, String platterType)
            +getBasePrice() double
            +getPrice() double
        }

        class Beyaynetu {
            +Beyaynetu(String size)
            +getName() String
        }

        class DoroSpecial {
            +DoroSpecial(String size)
            +getName() String
        }

        class KitfoSpecial {
            +KitfoSpecial(String size)
            +getName() String
        }

        class Topping {
            -String name
            -String category
            -double price
            -int quantity
            +Topping(String name, String category, double price)
            +Topping(String name, String category, double price, int quantity)
            +getName() String
            +getCategory() String
            +getPrice() double
            +getQuantity() int
            +setQuantity(int quantity) void
            +getTotalPrice() double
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
    }

    namespace util {
        class ConsoleColors {
            +String RESET$
            +String BOLD$
            +String CYAN$
        }

        class ReceiptWriter {
            +saveReceipt(Order order)$ void
        }
    }

    Item <|-- InjeraPlatter : extends (Is-A)
    InjeraPlatter <|-- Beyaynetu
    InjeraPlatter <|-- DoroSpecial
    InjeraPlatter <|-- KitfoSpecial
    Item "0..*" --o "1" Order : items
    Drink "0..*" --o "1" Order : drinks
    Side "0..*" --o "1" Order : sides
    Topping "0..*" --o "1" Item : toppings

    Application ..> UserInterface : creates
    UserInterface --> "1" Order : currentOrder
    UserInterface ..> Menu : uses
    UserInterface ..> ReceiptWriter : calls
    UserInterface ..> ConsoleColors : uses
    ReceiptWriter ..> Order : reads
    Menu ..> InjeraPlatter : creates
    Menu ..> Topping : creates
    Menu ..> Drink : creates
    Menu ..> Side : creates
```

## Author

Eneb Nuri

**Project:** Capstone 2 – Custom Food Shop Application  
**Language:** Java  
**Version:** 1.0