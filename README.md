# Restaurant Ordering System

A text-based Java program that lets a customer browse a restaurant menu, build an order, and check out with a printed receipt.

## Features
- View the menu (food, sides, drinks, desserts)
- Add items with a quantity (adding the same item again increases its quantity)
- Remove items from the order
- Search the menu by name
- Sort the menu by price or by name
- View the current order with a running total
- Check out and print a receipt

## Classes
| Class | What it does |
|---|---|
| `Main` | Starts the program, shows the options, and reads the user's choices |
| `menu` | Holds all menu items and handles displaying, searching (linear search), and sorting (hand-written selection sort) |
| `Menuitem` | One menu item: name, price, and category |
| `Order` | The customer's order, stored in a custom linked list with quantities, plus the total calculation |
| `Customer` | The customer's name and their order |
| `Receipt` | Prints the final formatted receipt |

## How to run
**In Eclipse:** open the project, right-click `Main.java`, and choose **Run As → Java Application**.

**In a terminal:**
```
javac -d bin src/*.java
java -cp bin Main
```
