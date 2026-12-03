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
│   │   │       │   ├── Drink.java
│   │   │       │   ├── InjeraPlatter.java
│   │   │       │   ├── Item.java
│   │   │       │   ├── Menu.java
│   │   │       │   ├── Order.java
│   │   │       │   ├── Side.java
│   │   │       │   └── Topping.java
│   │   │       ├── ui/
│   │   │       │   └── UserInterface.java
│   │   │       ├── util/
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

## Author

Eneb Nuri

**Project:** Capstone 2 – Custom Food Shop Application  
**Language:** Java  
**Version:** 1.0