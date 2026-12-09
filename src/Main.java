import java.util.Scanner;

/**
 * Starts the program, shows the options, and sends the user's choices
 * to the other classes.
 */
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        menu theMenu = new menu();

        System.out.println("Welcome to the Restaurant Ordering System!");
        System.out.print("Enter the customer's name: ");
        Customer customer = new Customer(input.nextLine().trim());

        boolean running = true;
        while (running) {
            printOptions();
            int choice = readInt(input, "Choose an option: ");

            switch (choice) {
                case 1:
                    theMenu.display();
                    break;
                case 2:
                    addToOrder(input, theMenu, customer);
                    break;
                case 3:
                    removeFromOrder(input, customer);
                    break;
                case 4:
                    System.out.print("Type part of an item name to search: ");
                    theMenu.search(input.nextLine().trim());
                    break;
                case 5:
                    int sortChoice = readInt(input, "Sort by (1) price or (2) name? ");
                    theMenu.sort(sortChoice == 1);
                    theMenu.display();
                    break;
                case 6:
                    customer.getOrder().display();
                    break;
                case 7:
                    if (customer.getOrder().isEmpty()) {
                        System.out.println("Your order is empty. Add something first.");
                    } else {
                        Receipt.print(customer);
                        running = false;
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Please choose a number from the list.");
            }
        }
        input.close();
    }

    private static void printOptions() {
        System.out.println("\n1. View menu");
        System.out.println("2. Add item to order");
        System.out.println("3. Remove item from order");
        System.out.println("4. Search menu");
        System.out.println("5. Sort menu");
        System.out.println("6. View current order");
        System.out.println("7. Check out");
        System.out.println("0. Quit");
    }

    private static void addToOrder(Scanner input, menu theMenu, Customer customer) {
        theMenu.display();
        int number = readInt(input, "Item number to add: ");
        if (number < 1 || number > theMenu.size()) {
            System.out.println("That item number is not on the menu.");
            return;
        }
        int quantity = readInt(input, "Quantity: ");
        if (quantity < 1) {
            System.out.println("Quantity must be at least 1.");
            return;
        }
        Menuitem item = theMenu.getItem(number - 1);
        customer.getOrder().addItem(item, quantity);
        System.out.println("Added " + quantity + " x " + item.getName() + ".");
    }

    private static void removeFromOrder(Scanner input, Customer customer) {
        customer.getOrder().display();
        if (customer.getOrder().isEmpty()) {
            return;
        }
        System.out.print("Type the name of the item to remove: ");
        String name = input.nextLine().trim();
        if (customer.getOrder().removeItem(name)) {
            System.out.println("Removed " + name + ".");
        } else {
            System.out.println("That item is not in your order.");
        }
    }

    /** Keeps asking until the user types a whole number. */
    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
            }
        }
    }
}
