/**
 * Takes a finished order and prints a formatted receipt.
 */
public class Receipt {

    public static void print(Customer customer) {
        Order order = customer.getOrder();
        System.out.println("\n====================================");
        System.out.println("            RECEIPT");
        System.out.println("====================================");
        System.out.println("Customer: " + customer.getName());
        System.out.println("------------------------------------");
        order.printLines();
        System.out.println("------------------------------------");
        System.out.printf("%-27s $%7.2f%n", "TOTAL:", order.calculateTotal());
        System.out.println("====================================");
        System.out.println("     Thank you for your order!");
        System.out.println("====================================");
    }
}
