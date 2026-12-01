/**
 * Stores the information for one item on the menu.
 */
public class Menuitem {
    private String name;
    private double price;
    private String category;

    public Menuitem(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return String.format("%-22s %-10s $%6.2f", name, category, price);
    }
}