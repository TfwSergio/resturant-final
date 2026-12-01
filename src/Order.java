/**
 * Holds the items a customer has chosen, along with quantities.
 * The items are stored in a linked list that I wrote myself.
 */
public class Order {

    // One node in the linked list: one ordered item plus its quantity.
    private class Node {
        Menuitem item;
        int quantity;
        Node next;

        Node(Menuitem item, int quantity) {
            this.item = item;
            this.quantity = quantity;
            this.next = null;
        }
    }

    private Node head;
    private int count;

    public Order() {
        head = null;
        count = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    /** Adds an item to the end of the list. If it is already there, adds to its quantity. */
    public void addItem(Menuitem item, int quantity) {
        if (head == null) {
            head = new Node(item, quantity);
            count++;
            return;
        }
        Node current = head;
        while (true) {
            if (current.item == item) {
                current.quantity += quantity;
                return;
            }
            if (current.next == null) {
                break;
            }
            current = current.next;
        }
        current.next = new Node(item, quantity);
        count++;
    }

    /** Removes an item from the list by updating the links. Returns true if it was found. */
    public boolean removeItem(String name) {
        if (head == null) {
            return false;
        }
        if (head.item.getName().equalsIgnoreCase(name)) {
            head = head.next;
            count--;
            return true;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.item.getName().equalsIgnoreCase(name)) {
                current.next = current.next.next;
                count--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Total calculation algorithm: loops through every item in the order,
     * multiplies price by quantity, and adds the results together.
     */
    public double calculateTotal() {
        double total = 0;
        Node current = head;
        while (current != null) {
            total += current.item.getPrice() * current.quantity;
            current = current.next;
        }
        return total;
    }

    /** Prints the current order. */
    public void display() {
        if (isEmpty()) {
            System.out.println("\nYour order is empty.");
            return;
        }
        System.out.println("\n------------ YOUR ORDER ------------");
        Node current = head;
        while (current != null) {
            System.out.printf("%-22s x%-3d $%7.2f%n", current.item.getName(), current.quantity,
                    current.item.getPrice() * current.quantity);
            current = current.next;
        }
        System.out.printf("%-27s $%7.2f%n", "Total:", calculateTotal());
        System.out.println("------------------------------------");
    }

    /** Prints one line per item for the receipt (used by the Receipt class). */
    public void printLines() {
        Node current = head;
        while (current != null) {
            System.out.printf("%-22s x%-3d $%7.2f%n", current.item.getName(), current.quantity,
                    current.item.getPrice() * current.quantity);
            current = current.next;
        }
    }
}