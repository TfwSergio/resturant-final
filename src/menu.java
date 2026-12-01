import java.util.ArrayList;

/**
 * Holds the list of all menu items. Handles displaying, searching, and sorting.
 */
public class menu {
    private ArrayList<Menuitem> items;

    public menu() {
        items = new ArrayList<Menuitem>();
        loadDefaultItems();
    }

    private void loadDefaultItems() {
        items.add(new Menuitem("Cheeseburger", 8.99, "Food"));
        items.add(new Menuitem("Chicken Sandwich", 7.99, "Food"));
        items.add(new Menuitem("Caesar Salad", 6.50, "Food"));
        items.add(new Menuitem("Margherita Pizza", 10.50, "Food"));
        items.add(new Menuitem("French Fries", 3.49, "Side"));
        items.add(new Menuitem("Onion Rings", 4.25, "Side"));
        items.add(new Menuitem("Cola", 1.99, "Drink"));
        items.add(new Menuitem("Lemonade", 2.25, "Drink"));
        items.add(new Menuitem("Iced Tea", 2.00, "Drink"));
        items.add(new Menuitem("Chocolate Cake", 4.99, "Dessert"));
    }

    public int size() {
        return items.size();
    }

    public Menuitem getItem(int index) {
        return items.get(index);
    }

    /** Prints the whole menu with a number next to each item. */
    public void display() {
        System.out.println("\n--------------- MENU ---------------");
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, items.get(i));
        }
        System.out.println("------------------------------------");
    }

    /**
     * Searching algorithm: loops through the menu one item at a time and
     * compares each name to the text the user typed (ignoring upper/lowercase).
     * Prints every match.
     */
    public void search(String text) {
        boolean found = false;
        System.out.println("\nSearch results for \"" + text + "\":");
        for (int i = 0; i < items.size(); i++) {
            String name = items.get(i).getName().toLowerCase();
            if (name.contains(text.toLowerCase())) {
                System.out.printf("%2d. %s%n", i + 1, items.get(i));
                found = true;
            }
        }
        if (!found) {
            System.out.println("No items matched.");
        }
    }

    /**
     * Sorting algorithm: selection sort, written by hand.
     * If byPrice is true, sorts from low to high price.
     * Otherwise sorts alphabetically by name.
     */
    public void sort(boolean byPrice) {
        for (int i = 0; i < items.size() - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < items.size(); j++) {
                if (isBefore(items.get(j), items.get(smallest), byPrice)) {
                    smallest = j;
                }
            }
            // swap the smallest item into position i
            Menuitem temp = items.get(i);
            items.set(i, items.get(smallest));
            items.set(smallest, temp);
        }
    }

    // Helper: returns true if a should come before b
    private boolean isBefore(Menuitem a, Menuitem b, boolean byPrice) {
        if (byPrice) {
            return a.getPrice() < b.getPrice();
        }
        return a.getName().compareToIgnoreCase(b.getName()) < 0;
    }
}